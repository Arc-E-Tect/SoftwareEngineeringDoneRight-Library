const { execFileSync } = require('node:child_process');
const path = require('node:path');
const { componentDirectory } = require('./component-commits');

function currentVersion(cwd = process.cwd()) {
    const component = componentDirectory(cwd);
    const prefix = component ? `${path.basename(component)}-v` : 'v';
    const tags = execFileSync('git', ['tag', '--merged', 'HEAD', '--list', `${prefix}[0-9]*`], { cwd })
        .toString().trim().split('\n').filter((tag) => {
            const version = tag.slice(prefix.length);
            return tag.startsWith(prefix)
                && /^[0-9]+\.[0-9]+\.[0-9]+(?:-[0-9A-Za-z.-]+)?(?:\+[0-9A-Za-z.-]+)?$/.test(version);
        });

    if (tags.length === 0) return null;

    const args = tags.flatMap((tag) => ['--match', tag]);
    const tag = execFileSync('git', ['describe', '--tags', '--abbrev=0', ...args], { cwd })
        .toString().trim();
    return tag.slice(prefix.length);
}

if (require.main === module) {
    const version = currentVersion();
    if (version === null) {
        console.error('No reachable version tag found for this project; using 0.0.0.');
    }
    console.log(version ?? '0.0.0');
}

module.exports = { currentVersion };

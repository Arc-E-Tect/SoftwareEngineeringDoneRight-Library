const { test } = require('node:test');
const assert = require('node:assert/strict');
const { execFileSync, spawnSync } = require('node:child_process');
const fs = require('node:fs');
const os = require('node:os');
const path = require('node:path');
const { currentVersion } = require('./current-version');

test('fallback versions use only reachable tags for the current project', (t) => {
    const root = fs.realpathSync(fs.mkdtempSync(path.join(os.tmpdir(), 'current-version-')));
    t.after(() => fs.rmSync(root, { recursive: true, force: true }));
    const git = (...args) => execFileSync('git', args, { cwd: root, stdio: 'pipe' }).toString().trim();
    git('init', '-q');
    git('config', 'user.email', 'test@example.invalid');
    git('config', 'user.name', 'Test');
    git('config', 'commit.gpgsign', 'false');
    git('config', 'core.hooksPath', '/dev/null');
    const commit = (name) => {
        fs.writeFileSync(path.join(root, 'file'), name);
        git('add', 'file');
        git('commit', '-q', '-m', name);
    };

    const spring = path.join(root, 'hexagonal-spring-rules');
    const unreleased = path.join(root, 'unreleased');
    fs.mkdirSync(spring);
    fs.mkdirSync(unreleased);
    commit('spring release');
    git('tag', 'hexagonal-spring-rules-v1.0.5');
    git('tag', 'v2.0.0');
    commit('other release');
    git('tag', 'api-only-transcriberj-wiremock-v0.3.0');
    git('tag', 'hexagonal-spring-rules-extra-v8.0.0');
    git('tag', 'hexagonal-spring-rules-v9-not-a-version');
    const unreachable = git('commit-tree', 'HEAD^{tree}', '-m', 'unreachable');
    git('tag', 'hexagonal-spring-rules-v9.0.0', unreachable);

    assert.equal(currentVersion(spring), '1.0.5');
    assert.equal(currentVersion(root), '2.0.0');
    assert.equal(currentVersion(unreleased), null);

    const result = spawnSync(process.execPath, [path.join(__dirname, 'current-version.js')], {
        cwd: unreleased, encoding: 'utf8',
    });
    assert.equal(result.status, 0);
    assert.equal(result.stdout.trim(), '0.0.0');
    assert.match(result.stderr, /No reachable version tag/);
});

test('fallback preserves prerelease suffixes', (t) => {
    const root = fs.realpathSync(fs.mkdtempSync(path.join(os.tmpdir(), 'current-version-')));
    t.after(() => fs.rmSync(root, { recursive: true, force: true }));
    const git = (...args) => execFileSync('git', args, { cwd: root, stdio: 'pipe' });
    git('init', '-q');
    git('config', 'user.email', 'test@example.invalid');
    git('config', 'user.name', 'Test');
    git('config', 'commit.gpgsign', 'false');
    git('config', 'core.hooksPath', '/dev/null');
    git('commit', '--allow-empty', '-q', '-m', 'release');
    git('tag', 'v1.2.3-rc.1');

    assert.equal(currentVersion(root), '1.2.3-rc.1');
});

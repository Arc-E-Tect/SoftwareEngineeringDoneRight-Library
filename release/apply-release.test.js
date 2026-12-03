const { test } = require('node:test');
const assert = require('node:assert/strict');
const { execFileSync, spawnSync } = require('node:child_process');
const fs = require('node:fs');
const os = require('node:os');
const path = require('node:path');

const script = path.join(__dirname, 'apply-release.sh');
const pushScript = path.join(__dirname, 'push-readme.sh');

function fixture(t) {
    const root = fs.mkdtempSync(path.join(os.tmpdir(), 'release-test-'));
    t.after(() => fs.rmSync(root, { recursive: true, force: true }));
    const remote = path.join(root, 'remote.git');
    const repo = path.join(root, 'repo');
    const other = path.join(root, 'other');
    const run = (cwd, ...args) => execFileSync('git', args, { cwd, stdio: 'pipe' }).toString().trim();
    run(root, 'init', '--bare', '--initial-branch=main', remote);
    run(root, 'clone', remote, repo);
    run(repo, 'config', 'user.name', 'Test');
    run(repo, 'config', 'user.email', 'test@example.invalid');
    fs.mkdirSync(path.join(repo, 'project'));
    fs.writeFileSync(path.join(repo, 'project', 'source'), 'tested\n');
    run(repo, 'add', '.');
    run(repo, 'commit', '-m', 'fix: tested');
    run(repo, 'push', '-u', 'origin', 'main');
    const sha = run(repo, 'rev-parse', 'HEAD');
    run(root, 'clone', remote, other);
    run(other, 'config', 'user.name', 'Test');
    run(other, 'config', 'user.email', 'test@example.invalid');
    const bin = path.join(root, 'bin');
    fs.mkdirSync(bin);
    fs.writeFileSync(path.join(bin, 'npx'), `#!/usr/bin/env bash
if [[ "$*" == *--dry-run* ]]; then
    echo "The next release version is \${TEST_VERSION}"
elif [[ -n "\${TEST_RACE:-}" && ! -f "$RUNNER_TEMP/raced" ]]; then
    touch "$RUNNER_TEMP/raced"
    mkdir -p "$TEST_OTHER/raced"
    echo changed > "$TEST_OTHER/raced/file"
    git -C "$TEST_OTHER" add .
    git -C "$TEST_OTHER" commit -m 'fix: concurrent change'
    git -C "$TEST_OTHER" push
    if [[ "$TEST_RACE" == tagged ]]; then git tag "project-v$TEST_VERSION"; fi
    echo '[rejected] main -> main (fetch first)'
    exit 1
else
    echo "Published release \${TEST_VERSION} on default channel"
fi
`, { mode: 0o755 });
    const env = {
        ...process.env,
        PATH: `${bin}${path.delimiter}${process.env.PATH}`,
        PROJECT_DIR: 'project',
        EXPECTED_VERSION: '1.2.3',
        TEST_VERSION: '1.2.3',
        GITHUB_SHA: sha,
        GITHUB_REF_NAME: 'main',
        RUNNER_TEMP: root,
        GITHUB_OUTPUT: path.join(root, 'output'),
        TEST_OTHER: other,
    };
    const advance = (file) => {
        fs.mkdirSync(path.dirname(path.join(other, file)), { recursive: true });
        fs.writeFileSync(path.join(other, file), 'changed\n');
        run(other, 'add', '.');
        run(other, 'commit', '-m', 'fix: another change');
        run(other, 'push');
    };
    const release = () => spawnSync('bash', [script], { cwd: repo, env, encoding: 'utf8' });
    return { env, advance, release, repo, run };
}

test('releases after another project advances the branch', (t) => {
    const f = fixture(t);
    f.advance('other/source');
    const result = f.release();
    assert.equal(result.status, 0, result.stderr + result.stdout);
    assert.match(fs.readFileSync(f.env.GITHUB_OUTPUT, 'utf8'), /released_version=1\.2\.3/);
});

test('refuses to release changed project sources', (t) => {
    const f = fixture(t);
    f.advance('project/source');
    const result = f.release();
    assert.notEqual(result.status, 0);
    assert.match(result.stdout, /changed after the build/);
});

test('refuses an existing release tag or a different calculated version', (t) => {
    const tagged = fixture(t);
    tagged.run(tagged.repo, 'tag', 'project-v1.2.3');
    const existing = tagged.release();
    assert.notEqual(existing.status, 0);
    assert.match(existing.stdout, /already exists/);

    const mismatch = fixture(t);
    mismatch.env.TEST_VERSION = '1.2.4';
    const result = mismatch.release();
    assert.notEqual(result.status, 0);
    assert.match(result.stdout, /Expected release 1\.2\.3/);
});

test('retries a branch race only when no release tag was created', (t) => {
    const retry = fixture(t);
    retry.env.TEST_RACE = 'safe';
    const result = retry.release();
    assert.equal(result.status, 0, result.stderr + result.stdout);
    assert.match(result.stdout, /checking whether retry/);

    const partial = fixture(t);
    partial.env.TEST_RACE = 'tagged';
    const refused = partial.release();
    assert.notEqual(refused.status, 0);
    assert.match(refused.stdout, /already exists/);
    assert.equal(fs.existsSync(partial.env.GITHUB_OUTPUT), false);
});

test('rebases a rejected README push but stops on conflicts', (t) => {
    for (const conflict of [false, true]) {
        const f = fixture(t);
        fs.writeFileSync(path.join(f.repo, 'project', 'source'), 'local\n');
        f.run(f.repo, 'add', '.');
        f.run(f.repo, 'commit', '-m', 'docs: update readme');
        f.advance(conflict ? 'project/source' : 'other/source');
        const result = spawnSync('bash', [pushScript], { cwd: f.repo, env: f.env, encoding: 'utf8' });
        if (conflict) {
            assert.notEqual(result.status, 0);
            assert.match(result.stderr + result.stdout, /CONFLICT/);
        } else {
            assert.equal(result.status, 0, result.stderr + result.stdout);
            assert.equal(f.run(f.repo, 'rev-parse', 'HEAD'), f.run(f.repo, 'rev-parse', 'origin/main'));
        }
    }
});

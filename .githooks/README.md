# Git Hooks

The repository hooks are a local, defense-in-depth layer. GitHub branch rules, secret push protection, and Actions restrictions remain the authoritative controls.

## Setup

Run this once after cloning:

```bash
./scripts/setup-hooks.sh
```

This sets the repository-local `core.hooksPath` to `.githooks` and verifies the hooks are executable.

## Hooks

### pre-commit

- Blocks keystore files (`.p12`, `.pfx`, `.jks`, and `.keystore`).
- Checks staged text files for likely hardcoded secret assignments.
- Runs `actionlint` on staged GitHub Actions workflow files.
- Rejects a `package.json` or `package-lock.json` that starts with a UTF-8 byte order mark.

The secret check allows documentation in `SECURITY`, `POLICY`, and `SECRET` files, sanitized example/template files, the hook source, and the Copilot instructions. It ignores values read at run time, such as `System.getenv(...)` and `providers.gradleProperty(...)`. It is not a substitute for GitHub secret scanning.

### pre-push

Checks a feature branch's pull-request state with GitHub CLI and blocks a push when its pull request is already closed or merged.

## Dependencies

- Git
- [GitHub CLI](https://cli.github.com/) for the pull-request state check
- [actionlint](https://github.com/rhysd/actionlint) when committing a workflow

The release workflows use `concurrency.queue: max`. Until actionlint includes
support for this field, build it from the pinned upstream revision
`644076a59742c2d1540ebd4686eab3c308f0e562` (rhysd/actionlint#654) and put
that binary on `PATH` when running the hook.

## Bypassing hooks

`git commit --no-verify` and `git push --no-verify` bypass local hooks. Use them only for an explicit, documented, reviewed exception. They do not bypass GitHub server-side protection.

#!/usr/bin/env bash
set -euo pipefail

project_dir="${PROJECT_DIR:-.}"
expected_version="${EXPECTED_VERSION:?EXPECTED_VERSION is required}"
tested_commit="${GITHUB_SHA:?GITHUB_SHA is required}"
branch="${GITHUB_REF_NAME:?GITHUB_REF_NAME is required}"
log_file="${RUNNER_TEMP:?RUNNER_TEMP is required}/semantic-release.log"
root="$(git rev-parse --show-toplevel)"
cd "$root"

if [[ "$project_dir" == "." ]]; then
  tag="v${expected_version}"
else
  tag="$(basename "$project_dir")-v${expected_version}"
fi

for attempt in 1 2 3; do
  git fetch --tags origin "$branch"
  remote_head="$(git rev-parse FETCH_HEAD)"
  git merge-base --is-ancestor "$tested_commit" "$remote_head"
  if ! git diff --quiet "$tested_commit" "$remote_head" -- "$project_dir"; then
    echo "::error::${project_dir} changed after the build; a new build is required before release."
    exit 1
  fi
  if git show-ref --verify --quiet "refs/tags/${tag}"; then
    echo "::error::Release tag ${tag} already exists; inspect the release before retrying."
    exit 1
  fi
  if [[ -n "$(git status --porcelain)" ]]; then
    echo "::error::The release worktree is not clean; refusing to retry."
    exit 1
  fi

  ahead="$(git rev-list --count "${remote_head}..HEAD")"
  if [[ "$ahead" != "0" ]]; then
    subject="$(git log -1 --format=%s)"
    if [[ "$ahead" != "1" || "$subject" != "chore(release): release ${expected_version}"* ]]; then
      echo "::error::Unexpected local commits in the release worktree."
      exit 1
    fi
  fi
  git rebase "$remote_head"

  cd "$root/$project_dir"
  if npx semantic-release --dry-run 2>&1 | tee "$log_file"; then
    dry_status=0
  else
    dry_status=$?
  fi
  if [[ "$dry_status" == "0" ]] && ! grep -q 'is behind the remote one' "$log_file"; then
    calculated="$(sed -nE 's/.*[Tt]he next release version is ([0-9]+\.[0-9]+\.[0-9]+(-[0-9A-Za-z.]+)?).*/\1/p' "$log_file" | head -1)"
    if [[ "$calculated" != "$expected_version" ]]; then
      echo "::error::Expected release ${expected_version}, but the current release calculation returned ${calculated:-none}."
      exit 1
    fi
    if npx semantic-release 2>&1 | tee "$log_file"; then
      status=0
    else
      status=$?
    fi
    released="$(sed -nE -e 's/.*Release ([0-9]+\.[0-9]+\.[0-9]+(-[0-9A-Za-z.]+)?) published on .*/\1/p' -e 's/.*Published release ([0-9]+\.[0-9]+\.[0-9]+(-[0-9A-Za-z.]+)?) .*/\1/p' "$log_file" | head -1)"
    if [[ "$status" == "0" && "$released" == "$expected_version" ]]; then
      echo "released_version=${released}" >> "${GITHUB_OUTPUT:?GITHUB_OUTPUT is required}"
      exit 0
    fi
  fi
  cd "$root"

  if ! grep -qE 'is behind the remote one|cannot lock ref.*expected|\[rejected\].*(fetch first|non-fast-forward)' "$log_file"; then
    echo "::error::Release did not publish the expected version; inspect the semantic-release output."
    exit 1
  fi
  latest="$(git ls-remote --heads origin "refs/heads/${branch}")"
  latest="${latest%%[[:space:]]*}"
  if [[ -z "$latest" || "$latest" == "$remote_head" ]]; then
    echo "::error::Release failed without an observable branch advance; refusing to retry."
    exit 1
  fi
  echo "::warning::${branch} advanced during release; checking whether retry ${attempt} is safe."
done

echo "::error::The release branch advanced on every attempt."
exit 1

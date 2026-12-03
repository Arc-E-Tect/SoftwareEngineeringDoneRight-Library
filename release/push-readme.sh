#!/usr/bin/env bash
set -euo pipefail

branch="${GITHUB_REF_NAME:?GITHUB_REF_NAME is required}"
log_file="${RUNNER_TEMP:?RUNNER_TEMP is required}/readme-push.log"
for attempt in 1 2 3; do
  if git push 2>&1 | tee "$log_file"; then
    exit 0
  fi
  if ! grep -qE '\[rejected\].*(fetch first|non-fast-forward)|cannot lock ref.*expected' "$log_file"; then
    echo "::error::README push failed; refusing to retry an unexpected error."
    exit 1
  fi
  git fetch origin "$branch"
  if git merge-base --is-ancestor HEAD FETCH_HEAD; then
    exit 0
  fi
  if git merge-base --is-ancestor FETCH_HEAD HEAD; then
    echo "::error::README push was rejected without a branch advance."
    exit 1
  fi
  echo "::warning::README push raced with another change; rebasing after attempt ${attempt}."
  git rebase FETCH_HEAD
done

echo "::error::README push was rejected on every attempt."
exit 1

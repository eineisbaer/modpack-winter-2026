#!/bin/sh
# Spiegelt den aktuellen Stand (HEAD) als einen neuen Commit nach GitHub.
# Der Verlauf von main geht nicht nach GitHub, weil er die private Mailadresse enthält.
# Die Commits auf GitHub tragen nur Name und noreply-Adresse aus der lokalen Git-Config:
#   git config github.name  <GitHub-Login>
#   git config github.email <ID+Login@users.noreply.github.com>
# Remote: git remote add github git@github.com:<Login>/modpack-winter-2026.git
# Aufruf nach jedem "git push server HEAD":  ./push-github.sh
set -eu
cd "$(dirname "$0")"

name=$(git config github.name)
mail=$(git config github.email)
tree=$(git rev-parse 'HEAD^{tree}')

if git rev-parse -q --verify refs/heads/github >/dev/null; then
    parent=$(git rev-parse refs/heads/github)
    if [ "$(git rev-parse "$parent^{tree}")" = "$tree" ]; then
        echo "GitHub-Stand ist schon aktuell."
        exit 0
    fi
    set -- -p "$parent"
else
    set --
fi

msg=$(git log -1 --format=%s HEAD)
new=$(GIT_AUTHOR_NAME="$name" GIT_AUTHOR_EMAIL="$mail" \
      GIT_COMMITTER_NAME="$name" GIT_COMMITTER_EMAIL="$mail" \
      git commit-tree "$tree" "$@" -m "$msg")
git update-ref refs/heads/github "$new"
git push github refs/heads/github:refs/heads/main

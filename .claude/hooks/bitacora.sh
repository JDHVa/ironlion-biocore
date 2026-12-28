#!/bin/sh
# Counts user messages per session and asks for a session log every 15.
limit=15
dir="${CLAUDE_PROJECT_DIR:-.}/bitacoras"
id=$(tr -d '\r\n' | sed -n 's/.*"session_id"[[:space:]]*:[[:space:]]*"\([A-Za-z0-9-]*\)".*/\1/p')
[ -n "$id" ] || exit 0
mkdir -p "$dir/.contador" || exit 0
file="$dir/.contador/$id"
count=$(cat "$file" 2>/dev/null)
case "$count" in ''|*[!0-9]*) count=0 ;; esac
count=$((count + 1))
echo "$count" > "$file"
if [ $((count % limit)) -eq 0 ]; then
  echo "This conversation has reached $count user messages. After answering, write or update the session log in bitacoras/ as CLAUDE.md describes, then insist that the user continue in a new conversation and give them the message to paste."
fi
exit 0

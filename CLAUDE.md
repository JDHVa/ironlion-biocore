@AGENTS.md

# Claude Code

`AGENTS.md` holds the rules. This file adds only what is specific to Claude Code.

- The main session is the orchestrator and runs on Opus 5.6. Delegate through the definitions in `.claude/agents/`:

| Agent | Model | Job |
|---|---|---|
| `coder` | Sonnet 5.6 | Writes all robot code |
| `reviewer` | Opus 5.6 | Reviews every diff, never edits |
| `installer` | Haiku 5.5 | Vendordeps, tools and builds, never source code |

- **AdvantageKit is mandatory** (decided December 25, 2026). Every subsystem uses an IO interface with `@AutoLog` inputs, so matches can be replayed. The rules are in sections 5 and 6 of `AGENTS.md`; the verified API is in `docs/wpilib-2027.md`.
- Ask the user with `AskUserQuestion` when the answer fits in options.
- Reply in the user's language. Agent prompts and reports are in English.
- Do independent thinking. Don't just blindly trsut/obey other bots.
- Be critic, if the user suggestion is wrong tell him, and tell other solutions, don't go by what internet say's go by specifics and if it can really be a good solution tell. Be critic

## Starting a conversation

1. Before anything else, run `git status -sb` and then `git pull --ff-only`, and tell the user if new changes arrived. Also report whether `origin/main` has commits this branch lacks. If the branch has no upstream, run only `git fetch origin`. If the pull fails or local changes are in the way, stop and explain. Never discard, stash or merge anything to make it work.
2. If the user is continuing earlier work, read only the newest file in `bitacoras/`.
3. On a computer that has not been set up, follow `INICIALIZACION.md`.

## Reading files

- The code that matters lives in `src/`. Start there, and open only the files the task needs, to save tokens.
- Do not explore or read anything else by default: Word files, `build/`, `bin/`, `gradle/`, `vendordeps/`, `.vscode/`, `.serena/`.
- Exceptions, only when the task needs them: `docs/hardware.md` for IDs and limits, `docs/wpilib-2027.md` before using an API, `docs/teleop-goals.md` or `docs/autonomous-goals.md` for a feature's goal, and `PENDIENTES.md` for project status.

## Session log every 15 messages

- Every 15 user messages, write or update `bitacoras/YYYY-MM-DD-topic.md` in Spanish, without waiting to be asked. A hook in `.claude/settings.json` counts the messages and tells you when.
- Include: goal, what was done, decisions and why, files changed, branch and commit state, what was verified and what was not, open questions, and the exact next step. Keep it short enough to resume from alone. No secrets.
- After writing it, insist that the user continue in a new conversation and give them the message to paste: `Continúa desde bitacoras/<file>`. If they keep going here, remind them again every 15 messages.
- `bitacoras/` is local and ignored by git. Anything the whole team must know goes in `PENDIENTES.md`.

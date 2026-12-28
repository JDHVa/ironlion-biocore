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

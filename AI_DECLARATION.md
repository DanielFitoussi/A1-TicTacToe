# AI Declaration

## Tools used
- **Claude Code** (in the Android Studio terminal): wrote the code, tests and project files, from plans I reviewed and approved in plan mode.
- **Claude (chat)**: used as a tutor to explain commands and concepts, to help me review the agent's plans and diffs, and to keep a build journal.

## How I used them
- I wrote `SPEC.md` and `CLAUDE.md` with the agent before any app code, and added a rule to `CLAUDE.md` after each mistake.
- I approved every file edit and command manually. I did not use auto mode.
- I checked every change by reading the diff, running the unit tests and the build, the 7 previews, and the app on the emulator (rotation, dark mode, Hebrew, 200% font, landscape).
- `REVIEW_LOG.md` lists 7 things the agent got wrong, how I noticed and how I fixed them.

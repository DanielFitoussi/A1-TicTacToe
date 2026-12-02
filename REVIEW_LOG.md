# REVIEW_LOG

Assignment 1, Tic Tac Toe. Each entry records a case where the agent's output was wrong, how I noticed it, how it was fixed, and the rule added to CLAUDE.md.

## 1. Saver allowed in the state rule
- What was created: while writing CLAUDE.md, the agent's draft state rule allowed rememberSaveable with "saveable types or a Saver".
- Why it is wrong: Saver was not taught in class. The board must be kept as simple values only (a String or Ints), and turn and winner must be derived from the board.
- How it was noticed: I read the plan in plan mode before approving the file.
- The fix: I asked the agent to change the rule before the file was created.
- Rule added to CLAUDE.md: "rememberSaveable holds only simple values (a String or Ints), never objects, and no Saver. Derive turn and winner from the board; never store them."

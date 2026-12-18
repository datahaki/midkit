# CONVENTIONS.md — midkit

## Java Style Rules
- Indentation: **2 spaces** (no tabs).
- Control flow: **Braceless single-statement blocks** for `if`, `else`, `for`, and `while`.
- Null checks: **Do not** add `Objects.requireNonNull(...)` or explicit null checks on parameters.
- Testing & Git: Do **not** run Maven or create Git commits automatically; leave edits uncommitted for manual `mvn -o test` and review.


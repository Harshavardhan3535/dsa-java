# 19 - Valid Parentheses (LeetCode 20)

**Idea:** A closing bracket must match the **most recent** opening bracket that is still waiting. "Most recent first" is what a stack does.

**For each character:**
- Opening bracket: push it.
- Closing bracket: if the stack is empty, or the top is not its matching opening bracket, return false. Otherwise pop it.
- After the loop, return `stack.isEmpty()`. Unclosed brackets like `(((` leave the stack non-empty.

**The map:** `pairs` maps each closing bracket to the opening bracket it needs (`)` -> `(`, `]` -> `[`, `}` -> `{`). The stack answers "what is waiting?" and the map answers "what does this closing bracket need?".

**Order matters:** `stack.isEmpty()` comes first in the `||`, so `peek()` is never called on an empty stack.

**Other approach:** push the closing bracket that is expected for each opening bracket, then a closing bracket just has to equal the popped value. It needs no map.

**Complexity:** O(n) time, O(n) space.

**Mistakes:**
- I thought "if the matching bracket is in the stack, return true". True is decided only after the whole string, and only if the stack is empty. Returning at the first match would accept `()(`.
- I pushed every character first and then compared with the top, so a closing bracket always matched itself.
- I wrote `Stack.push(...)` with a capital S, which is the class name. Methods must be called on the variable `stack`.
- I hard-coded `')'` in the check instead of using the bracket that `c` needs.
- I used a `while` loop for the check. It is a `for` loop over the characters with an `if` inside.

# 20 - Min Stack (LeetCode 155)

**Problem:** Design a stack with `push`, `pop`, `top` and `getMin`, all in O(1). It is a design problem: LeetCode creates an object of the class and calls the methods in order.

**The hard part:** `getMin` must be O(1) even after `pop`. Scanning the stack would be O(n), and the stack alone does not remember which minimum came before.

**Idea:** Use a second stack, `minStack`, that always has the same size as the main stack. Each level holds the minimum of everything up to that level.
- `push(value)`: push it on `stack`. On `minStack`, push `value` if it is empty, otherwise the smaller of `value` and the current top of `minStack`.
- `pop()`: pop from **both** stacks, so the minimum returns to its earlier value automatically.
- `top()`: the top of `stack`.
- `getMin()`: the top of `minStack`.

**Why the minimum is pushed again when it did not change:** every value needs its own saved minimum so each `pop` can remove one entry from each stack. If an entry were skipped, the stacks would get out of step and `getMin` would fail after enough pops.

**Complexity:** O(1) time for every operation, O(n) extra space for `minStack`.

**Mistakes:**
- I was confused by the input format. The two lists are method names and their arguments, in order.
- I declared the stacks like local variables. They must be fields at the top of the class, outside the methods, so every method can see them and they survive between calls.
- I pushed to only one stack inside the `if` / `else`. `stack` gets every value, and `minStack` gets one entry for every value too.
- I called `minStack.peek()` while it was empty, which caused a NullPointerException. The empty case needs its own branch.
- I wrote `stack.pop(stack, minStack)`. A `pop` takes no arguments, so it needs two separate lines.
- I returned `minStack.peek()` from `top()`. `top()` is the main stack, and `getMin()` is the min stack.

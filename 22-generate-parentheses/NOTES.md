# 22 - Generate Parentheses (LeetCode 22)

**Idea:** Build each string one character at a time. Only two rules keep it valid:
- add `(` only if fewer than `n` opening brackets have been used (`open < n`)
- add `)` only if fewer closing than opening brackets have been used (`close < open`)

A string is complete when it has `2 * n` characters, and every string built this way is valid, so it goes straight into the result.

**Recursion:** a helper method `build(result, current, open, close, n)` calls itself with the string one character longer. `current + "("` makes a **new** string, so nothing has to be undone when a call returns.
- Stop condition: `current.length() == 2 * n` adds the string to `result` and returns.
- First call: `build(result, "", 0, 0, n)`.

**How many answers:** 1, 2, 5, 14 for n = 1, 2, 3, 4 (Catalan numbers). It does not grow by a fixed amount, which is why writing them by hand is easy to get wrong.

**Complexity:** the number of valid strings grows like 4^n / sqrt(n), and building each takes O(n), so the time is roughly O(4^n / sqrt(n)) times n. The recursion goes at most 2n calls deep.

**Mistakes:**
- I missed `()(())` in my hand-written list for n = 3, and listed only 7 of the 14 answers for n = 4. A system with two rules finds them all.
- I called a method named `backtrack` with three arguments, but the helper is `build` with five parameters. The name and the order of the arguments must match the declaration.

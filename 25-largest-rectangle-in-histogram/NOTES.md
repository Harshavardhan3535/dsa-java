# Largest Rectangle in Histogram (LeetCode 84)

## Method 1: previous and next smaller bar
Idea: for each bar, the widest rectangle with that bar's height stretches from the previous smaller bar to the next smaller bar. area = heights[i] * (nse - pse - 1). A stack of indexes finds both. Pop while the top bar is taller than the current bar: the current index is the nse, and the new top is the pse (-1 if the stack is empty). Bars left in the stack at the end have nse = n.
Complexity: O(n) time, O(n) space

## Method 2: one pass with a sentinel
Idea: loop to i == n and treat the last bar as height 0, so every bar gets popped. Width = i if the stack is empty, else i - st.peek() - 1.
Complexity: O(n) time, O(n) space

## Mistakes
- Wrote pseudocode, not Java: missing int on nse, psc, element and maxArea.
- Used .top() and .isempty() instead of .peek() and .isEmpty().
- Names did not match (psc and pse, nsc and nse, MaxArea and maxArea).
- Declared a method inside another method.
- Forgot the pop, and the loop condition skipped the last bar (i < n - 1).
- Compared the index instead of heights[index].

# Largest Rectangle in Histogram (LeetCode 84)

## Method 1: previous and next smaller bar (my approach)
Idea: for each bar, the widest rectangle with that bar's height stretches from the previous smaller bar (pse) to the next smaller bar (nse). area = heights[i] * (nse - pse - 1). A stack of indexes finds both. In the main loop, pop while the top bar is taller than the current bar: the current index is the nse, and the new top is the pse (-1 if the stack is empty). A second loop clears the bars left in the stack, where nse = n.
Complexity: O(n) time, O(n) space

## Method 2: one loop with a sentinel
Idea: loop to i == n and treat the last bar as height 0, so every bar gets popped in the same loop. Width = i if the stack is empty, else i - st.peek() - 1.
Complexity: O(n) time, O(n) space

## Mistakes
- Wrote pseudocode, not Java: missing int on nse, pse, element and maxArea.
- Used .top() and .isempty() instead of .peek() and .isEmpty().
- Names did not match (psc and pse, nsc and nse, MaxArea and maxArea).
- Declared a method inside another method.
- Forgot the pop, and the loop condition skipped the last bar (i < n - 1).
- Compared the index instead of heights[index].

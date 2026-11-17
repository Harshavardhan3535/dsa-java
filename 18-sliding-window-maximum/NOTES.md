# 18 - Sliding Window Maximum (LeetCode 239)

**Idea:** Keep a double-ended queue (deque) of **positions** whose values are in decreasing order. The front always holds the position of the maximum of the current window.

**For each `right`:**
1. While the value at the back of the deque is `<= nums[right]`, remove the back. Those numbers are smaller **and older**, so they can never be the maximum of any window that contains the new number.
2. Add `right` at the back.
3. If the front position is `<= right - k`, it has left the window, so remove the front.
4. If `right >= k - 1`, the window is complete: the answer for this window is `nums[front]`, stored at `right - k + 1`. The result has `nums.length - k + 1` slots.

**Why positions, not values:** with positions I can tell when the front has left the window.

**Deque ends:** the back removes smaller values (stack-like, newest first). The front removes numbers that left the window (queue-like, oldest first).

**Complexity:** O(n) time, because every position is added once and removed at most once. O(k) space for the deque. Looking at all k numbers of every window would be O(n * k). A max-heap would work in O(n log k).

**Mistakes:**
- I declared `int k = 0;` inside the method, which clashes with the parameter `k`. The window is derived from `right` and `k`; it needs no extra variables.
- I thought the deque was the window itself. It holds only the candidates for the maximum, in decreasing order.
- I thought the smaller values were removed from the front (FIFO). They are removed from the **back**.
- I wrote `peekFirst() <= right - k + 1`, which removed a number that was still inside the window. That emptied the deque and `peekFirst()` returned `null`, which crashed. The correct check is `<= right - k`.

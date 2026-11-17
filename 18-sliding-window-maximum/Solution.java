import java.util.ArrayDeque;
import java.util.Deque;

class Solution {

    // Monotonic deque of positions, values decreasing from front to back - O(n) time
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] result = new int[nums.length - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();     // positions; the front is the window maximum
        for (int right = 0; right < nums.length; right++) {
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[right]) {
                dq.pollLast();                      // smaller and older: can never be the maximum
            }
            dq.addLast(right);
            if (dq.peekFirst() <= right - k) {
                dq.pollFirst();                     // the front has left the window
            }
            if (right >= k - 1) {                   // the window is complete
                result[right - k + 1] = nums[dq.peekFirst()];
            }
        }
        return result;
    }
}

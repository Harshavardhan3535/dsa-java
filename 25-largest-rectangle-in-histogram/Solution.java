import java.util.*;

class Solution {

    // Method 1: my approach (previous and next smaller bar, stack of indexes)
    public int largestRectangleArea(int[] heights) {
        (paste your accepted code here)
    }

    // Method 2: one pass, with a 0-height sentinel at i == n
    public int largestRectangleArea2(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int maxArea = 0;
        int n = heights.length;

        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? 0 : heights[i];

            while (!st.isEmpty() && heights[st.peek()] > curr) {
                int height = heights[st.pop()];
                int width;
                if (st.isEmpty()) {
                    width = i;
                } else {
                    width = i - st.peek() - 1;
                }
                maxArea = Math.max(maxArea, height * width);
            }
            st.push(i);
        }
        return maxArea;
    }
}

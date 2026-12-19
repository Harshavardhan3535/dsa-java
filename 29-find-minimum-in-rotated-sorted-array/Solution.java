class Solution {

    // Method 1 (accepted): low/high, keep the smallest value seen in ans
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length - 1;
        int ans = Integer.MAX_VALUE;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[low] <= nums[mid]) {
                // left half is sorted, so its smallest value is nums[low]
                ans = Math.min(ans, nums[low]);
                low = mid + 1;
            } else {
                // right half is sorted, so nums[mid] is the smallest of mid..high
                ans = Math.min(ans, nums[mid]);
                high = mid - 1;
            }
        }
        return ans;
    }

    // Method 2: left/right, compare mid with the right end
    public int findMin2(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                // minimum is to the right of mid
                left = mid + 1;
            } else {
                // minimum is at mid or to its left
                right = mid;
            }
        }
        return nums[left];
    }
}

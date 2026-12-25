class Solution {

    // Method 1 (accepted): binary search on the partition of the shorter array
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] smaller = nums1.length > nums2.length ? nums2 : nums1;
        int[] larger = nums1.length > nums2.length ? nums1 : nums2;
        int total = nums1.length + nums2.length;
        int low = 0, high = smaller.length;
        while (low <= high) {
            int x = (low + high) / 2;
            int y = (total + 1) / 2 - x;
            int l1 = x == 0 ? Integer.MIN_VALUE : smaller[x - 1];
            int r1 = x == smaller.length ? Integer.MAX_VALUE : smaller[x];

            int l2 = y == 0 ? Integer.MIN_VALUE : larger[y - 1];
            int r2 = y == larger.length ? Integer.MAX_VALUE : larger[y];
            if (l1 <= r2 && l2 <= r1) {
                if (total % 2 == 0) {
                    return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
                } else {
                    return Math.max(l1, l2);
                }
            } else if (l1 > l2) {
                high = x - 1;
            } else {
                low = x + 1;
            }
        }
        return 0;
    }

    // Method 2: merge both arrays into one sorted array, then take the middle
    public double findMedianMerge(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        int[] merged = new int[n1 + n2];
        int i = 0, j = 0, k = 0;

        while (i < n1 && j < n2) {
            if (nums1[i] < nums2[j]) {
                merged[k++] = nums1[i++];
            } else {
                merged[k++] = nums2[j++];
            }
        }
        while (i < n1) {
            merged[k++] = nums1[i++];
        }
        while (j < n2) {
            merged[k++] = nums2[j++];
        }

        int n = merged.length;
        if (n % 2 == 1) {
            return merged[n / 2];
        }
        return (merged[n / 2] + merged[n / 2 - 1]) / 2.0;
    }

    // Method 3: two pointers, walk to the middle and keep only the last two values
    public double findMedianTwoPointers(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        int n = n1 + n2;
        int i = 0, j = 0;
        int prev = 0, curr = 0;

        for (int count = 0; count <= n / 2; count++) {
            prev = curr;
            if (i < n1 && (j >= n2 || nums1[i] <= nums2[j])) {
                curr = nums1[i++];
            } else {
                curr = nums2[j++];
            }
        }

        if (n % 2 == 1) {
            return curr;
        }
        return (prev + curr) / 2.0;
    }
}

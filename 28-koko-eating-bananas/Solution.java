class Solution {

    // Method 1 (main): binary search on the eating speed
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = getMax(piles);
        int ans = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            long totalHrs = time(piles, mid);

            if (totalHrs <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    // Method 2: brute force, try speed 1, 2, 3 ... until it fits in h hours
    public int minEatingSpeedBruteForce(int[] piles, int h) {
        int max = getMax(piles);
        for (int k = 1; k <= max; k++) {
            if (time(piles, k) <= h) {
                return k;
            }
        }
        return max;
    }

    // Find the biggest pile
    private int getMax(int[] piles) {
        int max = 0;
        for (int pile : piles) {
            max = Math.max(max, pile);
        }
        return max;
    }

    // Total hours needed at speed k
    private long time(int[] piles, int k) {
        long hours = 0;
        for (int pile : piles) {
            hours += (pile + (long) k - 1) / k;
        }
        return hours;
    }
}

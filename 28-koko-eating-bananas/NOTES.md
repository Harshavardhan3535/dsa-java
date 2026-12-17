# Koko Eating Bananas (LeetCode 875)

Idea: the answer is a speed k between 1 and the biggest pile. If a speed works, every faster speed works too, so binary search on k. For a speed, hours = sum of ceil(pile / k). If total hours <= h, save the speed as the answer and try a smaller one (high = mid - 1). Otherwise try a bigger one (low = mid + 1).

## Method 1 (main): binary search on speed
Complexity: O(n log(max pile)) time, O(1) space

## Method 2: brute force
Try speeds 1, 2, 3 ... and return the first one that fits in h hours. Same hours helper.
Complexity: O(n * max pile) time, O(1) space. Too slow for large input, so it gets Time Limit Exceeded.

Round up without a double: (pile + k - 1) / k. Math.ceil(pile / k) does not work, because int / int drops the fraction before ceil runs.
Total hours is a long, because 10^4 piles of 10^9 at speed 1 is about 10^13.

## Mistakes
- Called minEatingSpeed(piles, mid) inside itself instead of the hours helper, which loops forever (StackOverflowError).
- Wrote hours+ = instead of hours +=.
- Used ceil(arr[i] / hourly) with int division, so it never rounded up.
- Brute force started at speed 0 (divide by zero), and max(arr) is not a Java method.
- Redeclared int ans and int high inside the loop.
- Used different names for the same variable (total high and total hrs).

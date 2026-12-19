# Find Minimum in Rotated Sorted Array (LeetCode 153)

Idea: after rotation, at least one half around mid is sorted. Use that to throw away half each step.

## Method 1 (accepted): low/high with ans
If nums[low] <= nums[mid], the left half is sorted, so its smallest is nums[low]. Save it in ans and go right (low = mid + 1). Otherwise the right half is sorted, so nums[mid] is the smallest of that part. Save it in ans and go left (high = mid - 1).
Complexity: O(log n) time, O(1) space

## Method 2: left/right with nums[right]
If nums[mid] > nums[right], the minimum is to the right of mid (left = mid + 1). Otherwise mid could be the minimum, so keep it (right = mid, not mid - 1). Loop is left < right, and the answer is nums[left].
Complexity: O(log n) time, O(1) space

The plain linear scan is O(n), which is not allowed here.

## Mistakes
- Wrote nums - 1 and nums.lenght instead of nums.length - 1.
- Used INT_MAX and min(...), which are not Java. Java needs Integer.MAX_VALUE and Math.min.
- Used left in a method that only had low and high.
- Names did not match (nums and arr).
- My hand trace used values and "deleted" elements. The code works on indexes low, high and mid, and never deletes.
- Both methods in one class cannot share the name findMin.

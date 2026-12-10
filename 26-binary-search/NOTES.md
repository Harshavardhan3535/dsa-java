# Binary Search (LeetCode 704)

Idea: the array is sorted, so check the middle index. If nums[mid] is the target, return mid. If the target is smaller, search the left half (right = mid - 1). If bigger, search the right half (left = mid + 1). Stop when left > right and return -1.
mid = left + (right - left) / 2, not (left + right) / 2, so it cannot overflow.
Complexity: O(log n) time, O(1) space

Mistakes:
- Used values (-1 and 12) as left and right in my hand trace. left and right are indexes (0 and 5).
- Treated 13/2 as 6.5. In Java, int division gives 6.
- Wrote right = mid - 1 for a case that needs left = mid + 1.
- Check nums.length (with the dot) and keep return -1 after the while loop.

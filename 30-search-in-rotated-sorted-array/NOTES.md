# Search in Rotated Sorted Array (LeetCode 33)

## Method 1 (main): binary search on the sorted half
Idea: after rotation, at least one half around mid is sorted. If nums[mid] is the target, return mid. If nums[low] <= nums[mid], the left half is sorted: if the target lies between nums[low] and nums[mid], go left (high = mid - 1), else go right (low = mid + 1). Otherwise the right half is sorted: if the target lies between nums[mid] and nums[high], go right, else go left.
Complexity: O(log n) time, O(1) space

## Method 2: linear search
Check every element. Works, but O(n), and the problem asks for O(log n).

## Mistakes
- First version failed the hidden test cases: the right-sorted check used nums[high] > target. It must be target <= nums[high], because nums[high] can be the target. Test case: [5,1,3], target 3.
- First check compared against arr[target]. target is a value, not an index. The check is nums[mid] == target.
- Used arr in a method with the parameter nums.
- Used values (f = 1, h = 5, m = 3) in my side trace, not indexes (0, 4, 2).
- Missing semicolon after nums.length - 1.

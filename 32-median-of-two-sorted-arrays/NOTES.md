# Median of Two Sorted Arrays (LeetCode 4)

## Method 1 (accepted): partition with binary search
Idea: split both arrays so the left side holds (total + 1) / 2 elements. Take x elements from the smaller array and y = (total + 1) / 2 - x from the larger one. The split is valid when l1 <= r2 and l2 <= r1 (l = last on the left, r = first on the right). Then: odd total, median = max(l1, l2). Even total, median = (max(l1, l2) + min(r1, r2)) / 2.0. If not valid: l1 > l2 means x is too big (high = x - 1), else x is too small (low = x + 1).
Search only the smaller array, with low = 0 and high = smaller.length (zero or all of it can be taken). A missing left side is Integer.MIN_VALUE, a missing right side is Integer.MAX_VALUE.
Complexity: O(log(min(m, n))) time, O(1) space

## Method 2: merge
Merge both sorted arrays like merge sort, then read the middle one or two values.
Complexity: O(m + n) time, O(m + n) space

## Method 3: two pointers with a counter
Walk through the arrays the same way as the merge, but stop after n / 2 + 1 steps and keep only the last two values (prev and curr). No extra array.
Complexity: O((m + n) / 2), which is O(m + n) time, O(1) space

Methods 2 and 3 are fine for small input, but the problem asks for O(log(m + n)), so method 1 is the answer.

## Mistakes
- Wrote sizeof(arr1[]), which is C++. Java uses nums1.length.
- Used arr1, arr2, arr and nums1, nums2 in the same method.
- Never declared the merged list and used arr3[j++] (the list being built) in the second leftover loop instead of nums2.
- Missing / 2.0 in the even case, and used [ ] on a list.
- Declared smaller, larger, total, low and high after the while loop, not before it.
- Used capital X in high = X - 1, and a space in "total length".
- Misread my own 15 as 18 in the merged example. Write numbers clearly.

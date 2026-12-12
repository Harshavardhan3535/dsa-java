# Search a 2D Matrix (LeetCode 74)

## Method 1: brute force
Idea: check every cell with two loops. Works, but ignores that the matrix is sorted.
Complexity: O(rows * cols) time, O(1) space

## Method 2 (main): binary search on flattened indexes
Idea: each row is sorted and each row starts after the previous row ends, so the whole matrix reads like one sorted array of rows * cols items. Binary search on index 0 to rows * cols - 1, and convert each mid back to a cell: row = mid / cols, col = mid % cols. No new array is built, only the index is converted.
Example: 3 x 4 matrix, mid = 5 gives row 1, col 1, which is 11.
Complexity: O(log(rows * cols)) time, O(1) space

## Mistakes
- Used m and n differently on two pages (m was rows on one, columns on the other). The formula mid / cols only works with the column count. Use the names rows and cols.
- Brute force loops used the wrong size and a - 1 (i < n - 1, j < m - 1), so the last row and column were skipped.
- Missing int on low, high, mid, row and col.
- Row-check idea was O(rows + log cols), not O(log(rows * cols)), so the flattened binary search is the main method.

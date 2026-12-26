# DSA in Java

My LeetCode practice in Java. I solve each problem on paper first, then code it, then write short notes on the idea and my mistakes.

| # | Problem | Approach | Time |
|---|---------|----------|------|
| 01 | [Two Sum](01-two-sum) | HashMap, one pass | O(n) |
| 02 | [Contains Duplicate](02-contains-duplicate) | HashSet / Sorting | O(n) / O(n log n) |
| 03 | [Valid Anagram](03-valid-anagram) | Sorting / HashMap count | O(n log n) / O(n) |
| 04 | [Group Anagrams](04-group-anagrams) | HashMap, sorted word as key | O(n k log k) |
| 05 | [Top K Frequent Elements](05-top-k-frequent-elements) | HashMap count + sort by count | O(n + m log m) |
| 06 | [Product of Array Except Self](06-product-of-array-except-self) | Prefix and suffix products | O(n) |
| 07 | [Longest Consecutive Sequence](07-longest-consecutive-sequence) | HashSet / Sorting | O(n) / O(n log n) |
| 08 | [Valid Palindrome](08-valid-palindrome) | Reverse and compare / Two pointers | O(n^2) / O(n) |
| 09 | [Two Sum II](09-two-sum-ii) | Two pointers on sorted array | O(n) time, O(1) space |
| 10 | [3Sum](10-3sum) | Sort, fix one, two pointers, skip duplicates | O(n^2) |
| 11 | [Container With Most Water](11-container-with-most-water) | Two pointers, move the shorter line | O(n) |
| 12 | [Trapping Rain Water](12-trapping-rain-water) | Prefix/suffix max arrays / Two pointers | O(n) |
| 13 | [Best Time to Buy and Sell Stock](13-best-time-to-buy-and-sell-stock) | One pass, track the minimum price so far | O(n) |
| 14 | [Longest Substring Without Repeating Characters](14-longest-substring-without-repeating-characters) | Sliding window with HashSet / last seen index | O(n) |
| 15 | [Longest Repeating Character Replacement](15-longest-repeating-character-replacement) | Sliding window with letter counts | O(n) |
| 16 | [Permutation in String](16-permutation-in-string) | Fixed-size sliding window with letter counts | O(n) |
| 17 | [Minimum Window Substring](17-minimum-window-substring) | Sliding window with need counts and a missing counter | O(m + n) |
| 18 | [Sliding Window Maximum](18-sliding-window-maximum) | Sliding window with a monotonic deque | O(n) |
| 19 | [Valid Parentheses](19-valid-parentheses) | Stack plus a map of bracket pairs | O(n) |
| 20 | [Min Stack](20-min-stack) | Two stacks, the second holds the running minimum | O(1) per operation |
| 21 | [Evaluate Reverse Polish Notation](21-evaluate-reverse-polish-notation) | Stack of numbers, operator pops two | O(n) |
| 22 | [Generate Parentheses](22-generate-parentheses) | Recursion with two rules (open < n, close < open) | O(4^n / sqrt(n)) strings |
| 24 | [Car Fleet](24-car-fleet) | sort + stack of arrival times | O(n log n) / O(n) |
| 25 | [Largest Rectangle in Histogram](25-largest-rectangle-in-histogram) | monotonic stack, previous and next smaller bar | O(n) / O(n) |
| 26 | [Binary Search](26-binary-search) | two pointers, halve the search range | O(log n) / O(1) |
| 27 | [Search a 2D Matrix](27-search-a-2d-matrix) | binary search on flattened index (brute force as method 1) | O(log(m*n)) / O(1) |
| 28 | [Koko Eating Bananas](28-koko-eating-bananas) | binary search on speed (brute force as method 2) | O(n log max) / O(1) |
| 29 | [Find Minimum in Rotated Sorted Array](29-find-minimum-in-rotated-sorted-array) | binary search on the sorted half (two methods) | O(log n) / O(1) |
| 30 | [Search in Rotated Sorted Array](30-search-in-rotated-sorted-array) | binary search on the sorted half (linear as method 2) | O(log n) / O(1) |
| 31 | [Time Based Key-Value Store](31-time-based-key-value-store) | HashMap + binary search on timestamps (TreeMap and parallel lists as methods 2 and 3) | set O(1), get O(log n) |
| 32 | [Median of Two Sorted Arrays](32-median-of-two-sorted-arrays) | partition with binary search on the shorter array (merge and two pointers as methods 2 and 3) | O(log(min(m,n))) / O(1) |
| 33 | [Reverse Linked List](33-reverse-linked-list) | iterative prev/temp/front (recursion and stack as methods 2 and 3) | O(n) / O(1) |

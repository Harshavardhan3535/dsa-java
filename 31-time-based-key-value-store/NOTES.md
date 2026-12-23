# Time Based Key-Value Store (LeetCode 981)

Idea: one key has many (timestamp, value) pairs. The problem guarantees set is called with increasing timestamps, so each key's list is already sorted. get(key, t) needs the value with the biggest timestamp <= t, so binary search that list.

## Method 1 (accepted): HashMap<String, ArrayList<TSValue>> + own binary search
TSValue holds ts and value. bsTS finds the last index with ts <= target: when ts <= target, save index = mid and go right (left = mid + 1), else go left. Index -1 means no value is early enough, so return "".
Complexity: set O(1), get O(log n) (n = entries of that key). Space O(total entries)

## Method 2: HashMap<String, TreeMap<Integer, String>>
floorKey(t) returns the biggest key <= t, or null. It replaces the whole binary search and the TSValue class.
Complexity: set O(log n) (TreeMap keeps keys sorted), get O(log n)

## Method 3: parallel lists
One list of times and one list of values per key, same index. The search finds the last index with time <= t. mid rounds up (hi - lo + 1) / 2 so lo = mid cannot loop forever. The ts.get(0) > timestamp check before the loop is needed, because without it the loop ends at index 0 even when every time is too big.
Complexity: set O(1), get O(log n)

## Mistakes
- Wrote Map<string, ...> (capital S needed) and Optional<TsValue> (TSValue).
- Used TSValue without defining the class (needs ts, value and a constructor in the same order as new TSValue(timestamp, value)).
- Passed ts (the variable being created) to bsTS instead of timestamp.
- Missing } after the first return in get, so bsTS ended up inside get ("illegal start of expression").
- Returned " " (a space) instead of "" (empty string).
- Wrote ts.get()value, missing the dot before value.

import java.util.*;

// Method 1 (accepted): HashMap of lists, my own binary search
class TimeMap {

    private static class TSValue {
        int ts;
        String value;

        TSValue(int ts, String value) {
            this.ts = ts;
            this.value = value;
        }
    }

    private Map<String, ArrayList<TSValue>> entriesByKey;

    public TimeMap() {
        entriesByKey = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        if (!entriesByKey.containsKey(key)) {
            entriesByKey.put(key, new ArrayList<>());
        }
        ArrayList<TSValue> tsValues = entriesByKey.get(key);
        tsValues.add(new TSValue(timestamp, value));
    }

    public String get(String key, int timestamp) {
        if (!entriesByKey.containsKey(key)) {
            return "";
        }
        ArrayList<TSValue> tsValues = entriesByKey.get(key);
        Optional<TSValue> result = bsTS(tsValues, timestamp);
        if (result.isEmpty()) {
            return "";
        }
        return result.get().value;
    }

    // find the last entry whose timestamp is <= target
    private Optional<TSValue> bsTS(ArrayList<TSValue> arr, int target) {
        int left = 0, right = arr.size() - 1;
        int index = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            TSValue cur = arr.get(mid);
            if (cur.ts <= target) {
                index = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        if (index == -1) {
            return Optional.empty();
        }
        return Optional.of(arr.get(index));
    }
}

// Method 2: TreeMap, floorKey does the search
class TimeMapTreeMap {

    private HashMap<String, TreeMap<Integer, String>> hashMap;

    public TimeMapTreeMap() {
        hashMap = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        hashMap.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
    }

    public String get(String key, int timestamp) {
        if (!hashMap.containsKey(key)) {
            return "";
        }
        TreeMap<Integer, String> timeValueMap = hashMap.get(key);
        Integer floorTimestamp = timeValueMap.floorKey(timestamp);
        return (floorTimestamp == null) ? "" : timeValueMap.get(floorTimestamp);
    }
}

// Method 3: two parallel lists (times and values), binary search that rounds mid up
class TimeMapParallelLists {

    private final Map<String, List<Integer>> times = new HashMap<>();
    private final Map<String, List<String>> values = new HashMap<>();

    public void set(String key, String value, int timestamp) {
        times.computeIfAbsent(key, k -> new ArrayList<>()).add(timestamp);
        values.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
    }

    public String get(String key, int timestamp) {
        List<Integer> ts = times.get(key);
        if (ts == null || ts.get(0) > timestamp) return "";

        int lo = 0, hi = ts.size() - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            if (ts.get(mid) <= timestamp) lo = mid;
            else hi = mid - 1;
        }
        return values.get(key).get(lo);
    }
}

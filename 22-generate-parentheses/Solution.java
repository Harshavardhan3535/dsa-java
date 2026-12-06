import java.util.ArrayList;
import java.util.List;

class Solution {

    // Build every valid string one character at a time with a recursive helper
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        build(result, "", 0, 0, n);
        return result;
    }

    private void build(List<String> result, String current, int open, int close, int n) {
        if (current.length() == 2 * n) {
            result.add(current);                            // a complete, valid string
            return;
        }
        if (open < n) {
            build(result, current + "(", open + 1, close, n);       // can still open a bracket
        }
        if (close < open) {
            build(result, current + ")", open, close + 1, n);       // can close an open bracket
        }
    }
}

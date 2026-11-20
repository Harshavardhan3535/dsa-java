import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

class Solution {

    // Stack of waiting opening brackets + a map from each closing bracket to its opening one
    public boolean isValid(String s) {
        Map<Character, Character> pairs = new HashMap<>();
        pairs.put(')', '(');
        pairs.put(']', '[');
        pairs.put('}', '{');

        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);                              // opening: wait for its match
            } else {
                if (stack.isEmpty() || !stack.peek().equals(pairs.get(c))) {
                    return false;                           // nothing waiting, or wrong type
                }
                stack.pop();                                // matched: the pair is done
            }
        }
        return stack.isEmpty();                             // true only if nothing is still waiting
    }
}

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {

    // Stack of numbers: an operator pops two, computes, and pushes the result - O(n) time
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int right = stack.pop();        // first pop is the right operand
                int left = stack.pop();         // second pop is the left operand
                int result = 0;
                if (token.equals("+")) {
                    result = left + right;
                } else if (token.equals("-")) {
                    result = left - right;
                } else if (token.equals("*")) {
                    result = left * right;
                } else {
                    result = left / right;      // int division drops the fraction
                }
                stack.push(result);
            } else {
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();                     // the one number left is the answer
    }
}

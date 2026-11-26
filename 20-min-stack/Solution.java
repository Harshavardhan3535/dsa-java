import java.util.ArrayDeque;
import java.util.Deque;

class MinStack {

    // Two stacks of the same size: one holds the values, one holds the minimum at each level
    Deque<Integer> stack = new ArrayDeque<>();
    Deque<Integer> minStack = new ArrayDeque<>();

    public MinStack() {
    }

    public void push(int value) {
        stack.push(value);
        if (minStack.isEmpty()) {
            minStack.push(value);                               // first value is the minimum
        } else {
            minStack.push(Math.min(value, minStack.peek()));    // smaller of new value and old minimum
        }
    }

    public void pop() {
        stack.pop();
        minStack.pop();                                         // keeps both stacks the same size
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();                                 // top of minStack is the current minimum
    }
}

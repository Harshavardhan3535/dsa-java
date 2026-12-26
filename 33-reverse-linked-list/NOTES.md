# Reverse Linked List (LeetCode 206)

## Method 1 (accepted): iterative with prev, temp, front
Idea: walk the list once. At each node: save temp.next in front, point temp.next back at prev, move prev to temp, move temp to front. The order matters: if temp.next = prev runs before front = temp.next, the rest of the list is lost. When temp is null, prev is the new head.
Complexity: O(n) time, O(1) space

## Method 2: recursion
Idea: reverse everything after head (reverseList(head.next) returns the new head), then make the next node point back at head (front.next = head) and cut head's own link (head.next = null). Base case: null or one node.
Complexity: O(n) time, O(n) space (recursion stack)

## Method 3: stack
Idea: push every value, then walk the list again and write the values back while popping. This changes the values, not the links, so it is the weakest answer (an interviewer expects the links to change).
Complexity: O(n) time, O(n) space

## Mistakes
- Notes were written in C++ (->, NULL, Node*, data, st.top()). Java uses ., null, ListNode, val, st.peek().
- Declared temp, prev and front as int. They are ListNode.
- Put temp.next = prev before front = temp.next, so front became prev and the list broke after one node.
- Missing return. The iterative method returns prev (head is now the last node).
- In the recursive method, left over lines from the iterative method (int temp = head; int prev = NULL;), wrote "new Head" with a space, called reverse() instead of reverseList(), and put return outside the method.
- Two methods with the same name in one class do not compile, so methods 2 and 3 have different names.

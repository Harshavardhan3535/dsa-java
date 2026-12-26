import java.util.*;

/**
 * Definition for singly-linked list (given by LeetCode).
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {

    // Method 1 (accepted): iterative, flip one link at a time
    public ListNode reverseList(ListNode head) {
        ListNode temp = head;
        ListNode prev = null;

        while (temp != null) {
            ListNode front = temp.next;  // save the next node first
            temp.next = prev;            // flip the link
            prev = temp;                 // move prev forward
            temp = front;                // move temp forward
        }
        return prev;
    }

    // Method 2: recursion, reverse the rest first, then fix this node
    public ListNode reverseListRecursive(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode newHead = reverseListRecursive(head.next);
        ListNode front = head.next;
        front.next = head;
        head.next = null;
        return newHead;
    }

    // Method 3: stack, push all values, then write them back in reverse order
    public ListNode reverseListStack(ListNode head) {
        Stack<Integer> st = new Stack<>();
        ListNode temp = head;

        while (temp != null) {
            st.push(temp.val);
            temp = temp.next;
        }

        temp = head;
        while (temp != null) {
            temp.val = st.pop();
            temp = temp.next;
        }
        return head;
    }
}

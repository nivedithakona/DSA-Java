// LeetCode 19 - Remove Nth Node From End of List
// Difficulty: Medium
// Topic: Linked List

/*
Approach:
1. Use two pointers: fast and slow with a dummy node before the head.
2. Move fast pointer n nodes ahead of slow pointer.
3. Move both pointers together until fast reaches the end.
4. Slow will be at the node just before the node that needs to be removed.
5. Remove the target node by changing slow.next.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        ListNode slow = dummy;
        ListNode fast = dummy;

        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }

        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;

        return dummy.next;
    }
}
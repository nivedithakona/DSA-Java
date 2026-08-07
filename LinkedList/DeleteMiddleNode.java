// LeetCode 2095 - Delete the Middle Node of a Linked List
// Difficulty: Medium
// Topic: Linked List

/*
Approach:
1. Use slow and fast pointers to find the middle node.
2. Move slow one step and fast two steps at a time.
3. Keep track of the node before slow using previous.
4. When fast reaches the end, slow will be at the middle node.
5. Remove the middle node by connecting previous.next to slow.next.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public ListNode deleteMiddle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }

        ListNode slow = head;
        ListNode fast = head;
        ListNode previous = null;

        while (fast != null && fast.next != null) {
            previous = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        previous.next = slow.next;

        return head;
    }
}
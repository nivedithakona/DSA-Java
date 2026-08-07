// LeetCode 206 - Reverse Linked List
// Difficulty: Easy
// Topic: Linked List

/*
Approach:
1. Use three pointers: previous, current, and next.
2. Store the next node before changing the current node's link.
3. Reverse current.next to point to previous.
4. Move previous and current one step forward.
5. Continue until current becomes null.
6. Previous will be the new head of the reversed list.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode previous = null;
        ListNode current = head;

        while (current != null) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }

        return previous;
    }
}
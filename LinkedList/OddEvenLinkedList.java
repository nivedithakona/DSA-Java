// LeetCode 328 - Odd Even Linked List
// Difficulty: Medium
// Topic: Linked List

/*
Approach:
1. Maintain two pointers: odd and even.
2. Store the head of the even list using evenHead.
3. Connect all nodes at odd positions together.
4. Connect all nodes at even positions together.
5. Move odd and even pointers forward after updating their links.
6. Attach the even list after the odd list.
7. Return the original head.

Note:
- "Odd" and "Even" refer to the node's position, not its value.
- The relative order of nodes within the odd and even groups is preserved.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null || head.next.next == null) {
            return head;
        }

        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;

        while (even != null && even.next != null) {
            odd.next = odd.next.next;
            even.next = even.next.next;

            odd = odd.next;
            even = even.next;
        }

        odd.next = evenHead;

        return head;
    }
}
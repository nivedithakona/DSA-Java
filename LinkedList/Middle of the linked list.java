// LeetCode 876 - Middle of the Linked List
// Difficulty: Easy
// Topic: Linked List, Two Pointers

/*
Approach:
1. Use two pointers: slow and fast, both starting from the head.
2. Move the slow pointer one step at a time.
3. Move the fast pointer two steps at a time.
4. When the fast pointer reaches the end of the list, the slow pointer will be at the middle.
5. If the list has an even number of nodes, the second middle node is returned.

Time Complexity: O(n)
- The fast pointer traverses the list once, so the total number of iterations is proportional to the number of nodes.

Space Complexity: O(1)
- Only two pointers are used, so no extra space is required.
*/

class Solution {
    public ListNode middleNode(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null) {
            if (fast.next == null) {
                break;
            }

            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }
}
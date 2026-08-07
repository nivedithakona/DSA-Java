// LeetCode 141 - Linked List Cycle
// Difficulty: Easy
// Topic: Linked List

/*
Approach:
1. Use two pointers: slow and fast.
2. Move slow one step at a time and fast two steps at a time.
3. If the linked list contains a cycle, slow and fast will eventually meet.
4. If fast reaches null, there is no cycle.

Time Complexity: O(n)
Space Complexity: O(1)
*/

public class Solution {
    public boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) {
            return false;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null) {
            if (fast.next == null) {
                break;
            }

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }
}
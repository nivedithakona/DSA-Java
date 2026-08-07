// LeetCode 142 - Linked List Cycle II
// Difficulty: Medium
// Topic: Linked List

/*
Approach:
1. Use two pointers, slow and fast, to detect whether a cycle exists.
2. Move slow one step and fast two steps at a time.
3. If slow and fast meet, a cycle exists.
4. Reset slow to the head of the list.
5. Move both slow and fast one step at a time.
6. The point where they meet again is the starting node of the cycle.
7. If no cycle exists, return null.

Time Complexity: O(n)
Space Complexity: O(1)
*/

public class Solution {
    public ListNode detectCycle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }

        ListNode slow = head;
        ListNode fast = head;

        // Detect cycle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                // Find the starting point of the cycle
                slow = head;

                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }

                return slow;
            }
        }

        return null;
    }
}
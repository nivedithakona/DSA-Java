// LeetCode 237 - Delete Node in a Linked List
// Difficulty: Medium
// Topic: Linked List

/*
Approach:
1. Copy the value of the next node into the current node.
2. Point the current node's next to the next node's next.
3. This effectively removes the next node.

Time Complexity: O(1)
Space Complexity: O(1)
*/

class Solution {
    public void deleteNode(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
// LeetCode 2 - Add Two Numbers
// Difficulty: Medium
// Topic: Linked List

/*
Approach:
1. Use a dummy node to build the result linked list.
2. Traverse both linked lists simultaneously.
3. Add the values of the current nodes along with the carry from the previous addition.
4. Store the last digit of the sum as the new node value.
5. Update carry using sum/10.
6. Continue until both lists are completely traversed.
7. If a carry remains after traversal, add it as the final node.

Time Complexity: O(max(m,n))
Space Complexity: O(1)
*/

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode temp1 = l1;
        ListNode temp2 = l2;

        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        int sum, carry = 0;

        while (temp1 != null || temp2 != null) {
            sum = 0;

            if (temp1 != null) {
                sum += temp1.val;
            }

            if (temp2 != null) {
                sum += temp2.val;
            }

            sum += carry;

            carry = sum / 10;

            curr.next = new ListNode(sum % 10);
            curr = curr.next;

            if (temp1 != null) {
                temp1 = temp1.next;
            }

            if (temp2 != null) {
                temp2 = temp2.next;
            }
        }

        if (carry == 1) {
            curr.next = new ListNode(carry);
        }

        return dummy.next;
    }
}
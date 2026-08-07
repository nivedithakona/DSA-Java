// LeetCode 234 - Palindrome Linked List
// Difficulty: Easy
// Topic: Linked List

/*
Approach:
1. Use slow and fast pointers to find the middle of the linked list.
2. Reverse the second half of the linked list.
3. Compare the first half with the reversed second half node by node.
4. If all corresponding values are equal, the list is a palindrome.
5. If any values are different, return false.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }

        if (head.next.next == null) {
            return head.val == head.next.val;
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

        ListNode previous = slow;
        ListNode current = slow.next;
        ListNode Next = slow.next.next;

        slow.next = null;

        while (Next != null) {
            current.next = previous;
            previous = current;
            current = Next;
            Next = Next.next;
        }

        current.next = previous;

        fast = head;

        while (current != null) {
            if (current.val != fast.val) {
                return false;
            }

            current = current.next;
            fast = fast.next;
        }

        return true;
    }
}
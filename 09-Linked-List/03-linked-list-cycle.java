/*
Problem: Linked List Cycle (LeetCode 141)
Pattern: Linked List
Approach: Fast and slow pointers — fast moves 2 steps, slow moves 1. If they ever meet, there's a cycle. If fast hits null first, there isn't one.
Time: O(n) | Space: O(1)
*/

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast) return true;
        }
        return false;
    }
}

/*
Problem: Find the Duplicate Number (LeetCode 287)
Link: https://leetcode.com/problems/find-the-duplicate-number/description/
Pattern: Linked List
Approach: Treat the array like a linked list where each value points to the next index. Run Floyd's cycle detection (fast/slow pointers) on it — the cycle entry point is the duplicate.
Time: O(n) | Space: O(1)
*/

class Solution {
    public int findDuplicate(int[] nums) {
        int slow = 0;
        int fast = 0;

        while (true) {
            slow = nums[slow];
            fast = nums[nums[fast]];

            if (slow == fast) {
                break;
            }
        }

        int slow2 = 0;

        while (true) {
            slow = nums[slow];
            slow2 = nums[slow2];

            if (slow == slow2) {
                return slow;
            }
        }
    }
}


import java.util.*;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int n = nums.length;

        int[] ans = new int[n - k + 1];

        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            // 1. Remove indices outside the current window
            while (!deque.isEmpty() &&
                   deque.peekFirst() <= i - k) {

                deque.removeFirst();
            }

            // 2. Remove smaller or equal elements from the back
            while (!deque.isEmpty() &&
                   nums[deque.peekLast()] <= nums[i]) {

                deque.removeLast();
            }

            // 3. Add current index
            deque.addLast(i);

            // 4. Store maximum when window is complete
            if (i >= k - 1) {
                ans[i - k + 1] = nums[deque.peekFirst()];
            }
        }

        return ans;
    }
}

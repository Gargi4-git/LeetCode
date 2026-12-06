
class Solution {

    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {

        maxSum = Integer.MIN_VALUE;

        solve(root);

        return maxSum;
    }

    private int solve(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int left = Math.max(0, solve(root.left));

        int right = Math.max(0, solve(root.right));

        // Maximum path passing through current node
        int currentSum = root.val + left + right;

        // Update global maximum
        maxSum = Math.max(maxSum, currentSum);

        // Return maximum contribution to parent
        return root.val + Math.max(left, right);
    }
}


class Solution {

    int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {

        diameter = 0;

        height(root);

        return diameter;
    }

    private int height(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int left = height(root.left);

        int right = height(root.right);

        // Update maximum diameter
        diameter = Math.max(diameter, left + right);

        // Return height to parent
        return 1 + Math.max(left, right);
    }
}

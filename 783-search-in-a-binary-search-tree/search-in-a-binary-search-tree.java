
class Solution {
    public TreeNode searchBST(TreeNode root, int val) {

        // If node doesn't exist
        if (root == null) {
            return null;
        }

        // If value is found
        if (root.val == val) {
            return root;
        }

        // If target is smaller, search left
        if (val < root.val) {
            return searchBST(root.left, val);
        }

        // If target is greater, search right
        return searchBST(root.right, val);
    }
}

class Solution {

    public int countNodes(TreeNode root) {

        if (root == null)
            return 0;

        int lh = findLeftHeight(root);
        int rh = findRightHeight(root);

        if (lh == rh)
            return (1 << lh) - 1;

        return 1 + countNodes(root.left)
                 + countNodes(root.right);
    }

    private int findLeftHeight(TreeNode root) {

        int height = 0;

        while (root != null) {
            height++;
            root = root.left;
        }

        return height;
    }

    private int findRightHeight(TreeNode root) {

        int height = 0;

        while (root != null) {
            height++;
            root = root.right;
        }

        return height;
    }
}
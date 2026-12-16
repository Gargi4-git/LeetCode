class Solution {

    int preIndex = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        preIndex = 0;

        return solve(preorder, inorder, 0, inorder.length - 1);
    }

    private TreeNode solve(int[] preorder, int[] inorder,
                           int start, int end) {

        if (start > end)
            return null;

        int rootVal = preorder[preIndex];
        preIndex++;

        TreeNode root = new TreeNode(rootVal);

        int mid = start;

        while (inorder[mid] != rootVal) {
            mid++;
        }

        root.left = solve(preorder, inorder, start, mid - 1);

        root.right = solve(preorder, inorder, mid + 1, end);

        return root;
    }
}
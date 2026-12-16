
class Solution {

    int postIndex;

    public TreeNode buildTree(int[] inorder, int[] postorder) {

        postIndex = postorder.length - 1;

        return solve(inorder, postorder, 0, inorder.length - 1);
    }

    private TreeNode solve(int[] inorder, int[] postorder,
                           int start, int end) {

        if (start > end)
            return null;

        int rootVal = postorder[postIndex];
        postIndex--;

        TreeNode root = new TreeNode(rootVal);

        int mid = start;

        while (inorder[mid] != rootVal) {
            mid++;
        }

        root.right = solve(inorder, postorder, mid + 1, end);

        root.left = solve(inorder, postorder, start, mid - 1);

        return root;
    }
}

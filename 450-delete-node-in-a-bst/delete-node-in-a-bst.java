
class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {

        // Step 1: Search for the node
        if (root == null) {
            return null;
        }

        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        }
        else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        }

        // Step 2: Node found
        else {

            // Case 1 and Case 2:
            // No left child
            if (root.left == null) {
                return root.right;
            }

            // No right child
            if (root.right == null) {
                return root.left;
            }

            // Case 3: Two children

            // Find inorder successor
            TreeNode successor = root.right;

            while (successor.left != null) {
                successor = successor.left;
            }

            // Replace current node's value
            root.val = successor.val;

            // Delete original successor
            root.right = deleteNode(root.right, successor.val);
        }

        return root;
    }
}

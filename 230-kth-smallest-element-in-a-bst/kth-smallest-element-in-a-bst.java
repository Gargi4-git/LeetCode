
import java.util.*;

class Solution {

    public int kthSmallest(TreeNode root, int k) {

        List<Integer> list = new ArrayList<>();

        inorder(root, list);

        return list.get(k - 1);
    }

    private void inorder(TreeNode root, List<Integer> list) {

        if (root == null) {
            return;
        }

        // Visit left subtree
        inorder(root.left, list);

        // Store current node
        list.add(root.val);

        // Visit right subtree
        inorder(root.right, list);
    }
}

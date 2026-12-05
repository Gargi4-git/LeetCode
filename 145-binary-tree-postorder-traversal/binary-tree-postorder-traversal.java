
import java.util.*;

class Solution {

    public List<Integer> postorderTraversal(TreeNode root) {

        List<Integer> ans = new ArrayList<>();

        postorder(root, ans);

        return ans;
    }

    private void postorder(TreeNode root, List<Integer> ans) {

        if (root == null) {
            return;
        }

        // Visit left subtree
        postorder(root.left, ans);

        // Visit right subtree
        postorder(root.right, ans);

        // Visit root
        ans.add(root.val);
    }
}

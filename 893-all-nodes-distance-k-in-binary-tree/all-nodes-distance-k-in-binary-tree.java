
import java.util.*;

class Solution {

    public List<Integer> distanceK(TreeNode root,
                                   TreeNode target, int k) {

        List<Integer> ans = new ArrayList<>();

        // Phase 1: Store parent pointers
        Map<TreeNode, TreeNode> parent = new HashMap<>();

        markParents(root, parent);

        // Phase 2: BFS from target
        Queue<TreeNode> q = new LinkedList<>();

        Set<TreeNode> visited = new HashSet<>();

        q.offer(target);
        visited.add(target);

        int distance = 0;

        while (!q.isEmpty()) {

            if (distance == k)
                break;

            int size = q.size();

            for (int i = 0; i < size; i++) {

                TreeNode curr = q.poll();

                // Visit left child
                if (curr.left != null &&
                    !visited.contains(curr.left)) {

                    q.offer(curr.left);
                    visited.add(curr.left);
                }

                // Visit right child
                if (curr.right != null &&
                    !visited.contains(curr.right)) {

                    q.offer(curr.right);
                    visited.add(curr.right);
                }

                // Visit parent
                TreeNode par = parent.get(curr);

                if (par != null &&
                    !visited.contains(par)) {

                    q.offer(par);
                    visited.add(par);
                }
            }

            distance++;
        }

        // All remaining nodes are at distance K
        while (!q.isEmpty()) {
            ans.add(q.poll().val);
        }

        return ans;
    }

    private void markParents(TreeNode root,
                             Map<TreeNode, TreeNode> parent) {

        if (root == null)
            return;

        if (root.left != null) {

            parent.put(root.left, root);
            markParents(root.left, parent);
        }

        if (root.right != null) {

            parent.put(root.right, root);
            markParents(root.right, parent);
        }
    }
}

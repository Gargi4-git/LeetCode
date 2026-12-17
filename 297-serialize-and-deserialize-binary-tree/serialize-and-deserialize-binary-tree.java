
import java.util.*;

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {

        StringBuilder sb = new StringBuilder();

        buildString(root, sb);

        return sb.toString();
    }

    // Helper function for serialization
    private void buildString(TreeNode root, StringBuilder sb) {

        // If node is NULL
        if (root == null) {
            sb.append("#,");
            return;
        }

        // Store current node's value
        sb.append(root.val).append(",");

        // Visit left subtree
        buildString(root.left, sb);

        // Visit right subtree
        buildString(root.right, sb);
    }


    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {

        Queue<String> queue = new LinkedList<>();

        String[] values = data.split(",");

        for (String value : values) {
            queue.offer(value);
        }

        return buildTree(queue);
    }

    // Helper function for deserialization
    private TreeNode buildTree(Queue<String> queue) {

        // If no values are left
        if (queue.isEmpty()) {
            return null;
        }

        // Get the next value
        String value = queue.poll();

        // If NULL marker is found
        if (value.equals("#")) {
            return null;
        }

        // Create a new node
        TreeNode root = new TreeNode(Integer.parseInt(value));

        // Build left subtree
        root.left = buildTree(queue);

        // Build right subtree
        root.right = buildTree(queue);

        return root;
    }
}

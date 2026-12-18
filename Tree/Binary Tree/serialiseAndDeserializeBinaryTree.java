/*
Serialization is the process of converting a data structure or object into a sequence of bits so that it can be stored in a file or memory buffer, or transmitted across a network connection link to be reconstructed later in the same or another computer environment.

Design an algorithm to serialize and deserialize a binary tree. There is no restriction on how your serialization/deserialization algorithm should work. You just need to ensure that a binary tree can be serialized to a string and this string can be deserialized to the original tree structure.

Clarification: The input/output format is the same as how LeetCode serializes a binary tree. You do not necessarily need to follow this format, so please be creative and come up with different approaches yourself.



Example 1:


Input: root = [1,2,3,null,null,4,5]
Output: [1,2,3,null,null,4,5]
Example 2:

Input: root = []
Output: []


Constraints:

The number of nodes in the tree is in the range [0, 104].
-1000 <= Node.val <= 1000
*/

import java.util.*;

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if (root == null) return "null";

        StringBuilder sb = new StringBuilder();
        StringBuilder temp = new StringBuilder();

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode curr = queue.poll();

            if(curr == null){
                sb.append("null,");
                continue;
            }

            sb.append(curr.val).append(",");
            queue.add(curr.left);
            queue.add(curr.right);

        }

        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data.equals("null")) return null;

        String arr[] = data.split(",");

        Queue<TreeNode> queue = new ArrayDeque<>();

        TreeNode root = new TreeNode(Integer.parseInt(arr[0]));
        queue.add(root);

        int i = 1;

        while (!queue.isEmpty() && i < data.length()) {

            TreeNode temp = queue.poll();

            // left
            if (!arr[i].equals( "null")) {
                temp.left = new TreeNode(Integer.parseInt(arr[i]));
                queue.add(temp.left);
            }
            i++;

            // right
            if (i < data.length() && !arr[i].equals( "null")) {
                temp.right = new TreeNode(Integer.parseInt(arr[i]));
                queue.add(temp.right);
            }
            i++;
        }

        return root;
    }
}
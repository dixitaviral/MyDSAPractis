/*
Given the root of a binary tree, return the postorder traversal of its nodes' values.



Example 1:

Input: root = [1,null,2,3]

Output: [3,2,1]

Explanation:



Example 2:

Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]

Output: [4,6,7,5,2,9,8,3,1]

Explanation:



Example 3:

Input: root = []

Output: []

Example 4:

Input: root = [1]

Output: [1]

Intution:

1. Bhai ques easy hai inorder me ans list me node.val beech me and pre order me pehle and then left right recursion until node is not null.
2. Post order me ans list me node.val add hoga sabse last me and usse pehle dono recursion call chalegi jo left and right recursion
    chalaegi jab tak null ni milta.

Khatam.

*/

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList();

        solve(root, list);

        return list;
    }

    public void solve(TreeNode node, List<Integer> ans){
        if(node == null) return;

        solve(node.left, ans);

        solve(node.right, ans);

        ans.add(node.val);
    }
}
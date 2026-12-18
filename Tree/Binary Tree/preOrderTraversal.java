/*
Given the root of a binary tree, return the preorder traversal of its nodes' values.



Example 1:

Input: root = [1,null,2,3]

Output: [1,2,3]

Explanation:



Example 2:

Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]

Output: [1,2,4,5,6,7,3,8,9]

Explanation:



Example 3:

Input: root = []

Output: []

Example 4:

Input: root = [1]

Output: [1]

Intution:

1. Bhai jese in order me ans.add left and right recursion ke beech me kiya tha vese hi isme
    pre order ke liye pehle hi store krte chalo.
2. Left and right recursion fir bad me.

Khatam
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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList();

        solve(root, list);

        return list;
    }

    public void solve(TreeNode node, List<Integer> ans){
        if(node == null) return;

        ans.add(node.val);

        solve(node.left, ans);
        solve(node.right, ans);
    }
}
/*

Given two integer arrays inorder and postorder where inorder is the inorder traversal of a binary tree and postorder is the postorder traversal of the same tree, construct and return the binary tree.



Example 1:


Input: inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]
Output: [3,9,20,null,null,15,7]
Example 2:

Input: inorder = [-1], postorder = [-1]
Output: [-1]

Intution:

1. Bhai intution for this is same as Tree/binaryTreeFromInorderAndPreorder.java, to usko refer karo.
2. The only diff jo hai vo mai batata hu
3. Post order me bro sequence hota hai left right root. Jo ki partially ulta smjho pre order se.
4. Post order me tumko root array ke last index se milege and since last index se first index tak aa re ho
    to root se pehle right aata hai then left aata hai.
5. To recursion call bhi pehle right ki hogi then left ki hogi. post order index i-- hoga.

Bas yhi sab diff hai baki sab same hai. Khatam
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
    Map<Integer, Integer> map = new HashMap();
    int i = 0;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        i = postorder.length-1;

        for(int i = 0; i < inorder.length; i++){
            map.put(inorder[i], i);
        }

        return make(inorder, postorder, 0, inorder.length-1);
    }

    public TreeNode make(int inorder[], int postorder[], int start, int end){
        if(start > end || i < 0) return null;

        int val = postorder[i--];
        int mid = map.get(val);

        TreeNode right = make(inorder, postorder, mid+1, end);
        TreeNode left = make(inorder, postorder, start, mid-1);

        return new TreeNode(val, left, right);
    }
}
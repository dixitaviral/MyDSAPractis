/*

Given the root of a binary tree, determine if it is a valid binary search tree (BST).

A valid BST is defined as follows:

The left subtree of a node contains only nodes with keys strictly less than the node's key.
The right subtree of a node contains only nodes with keys strictly greater than the node's key.
Both the left and right subtrees must also be binary search trees.


Example 1:


Input: root = [2,1,3]
Output: true
Example 2:


Input: root = [5,1,4,null,null,3,6]
Output: false
Explanation: The root node's value is 5 but its right child's value is 4.

Intuition:

1. Bhai ye ques jo hai sirf ek tarah se lagega else kafi complex solution hoga.
2. Dekho ek BST ki property use krke chlte hai. Or ye property isliye use kar re hai kyuki har ek node left and right apne ancester compare hogi
    ye ni ki sirf apne parent se compare karo, uske upar se bhi compare krna hoga.
3. Vo Property yahi hai ki har left node apne parent se to left and right ke according hogi, but parent ke upar jitni bhi nodes hai
    unko ancestor bol lo, agar left subtree to hai to choti hogi else right hai to badi hogi.
4. Ab bhai ek ancestor to hoga ni bohot sare ancestors hoge isliye sare ancestors se compare krne gye to ho gyi dikkat.
5. Isliye ek intuition use karege min and max range ki, aao dekhe:
    a. To bhai recursive function bana lo parameters me root node pass kar do and ek Long.MIN_VALUE pass kar do and Long.MAX_VALUE pass kar do.
    b. Abhi dekho root node jo hogi vo hamesha is min and max ke beech me hoga, to bhai agar ye ni hai to return false. else bhai
        recursive function call kar do with node.left, abhi min jo hai vohi rhega and ab humko pata hai left me sare number root.val se chote hoga
        to vo pass kar do.
    c. Abhi && condition me dusri right recursive call kar do jisme node.right, abhi min root.val kyuki right me sare root.val se bade hoge and
        max pass kar do.
    d. Abhi isi ko return kar do.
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
    public boolean isValidBST(TreeNode root) {
        return validateBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean validateBST(TreeNode node, long min, long max){
        if(node == null) return true;

        if(node.val <= min || node.val >= max) return false;

        return validateBST(node.left, min, node.val) && validateBST(node.right, node.val, max);
    }
}
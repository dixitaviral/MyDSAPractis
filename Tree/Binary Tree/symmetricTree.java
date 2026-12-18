/*
Given the root of a binary tree, check whether it is a mirror of itself (i.e., symmetric around its center).

 

Example 1:


Input: root = [1,2,2,3,4,4,3]
Output: true
Example 2:


Input: root = [1,2,2,null,3,null,3]
Output: false

Intution:

1. Bhai ye ques easy hai kafi bas solution click hona thora tought hai.
2. Aao dekhte hai solution:
    a. Bhai isme main issue ye hai ki agar tum ek node as param recursion function me 
        pass krte ho to dikkat hai.
    b. Kyuki tumko start root node se left and right maintain krna hoga. Root se left valo ko
        root se right vale se compare krna hoga.
    c. Jiske liye tumko recursion me 2 params pass krne hai root.left and root.right.
    d. Abhi scene ye hai ki left.left jao and right.right jao jab tak dono tarah null ni milta
        dono tarah null mila to badhiya return true, agar dono taraf null ni mila to msst return
        false.
    e. Abhi same left.right jao and right.left jao jab tak null ni milta dono me and same rteurn
        true if both null else return false.
    d. Abhi last me upar ki do recursion calls left && right && left.val == right.val.

Bas Khatam.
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
    public boolean isSymmetric(TreeNode root) {
        return solve(root.left, root.right);
    }

    public boolean solve(TreeNode left, TreeNode right){
        
        if(left == null && right == null) return true;

        if(left == null || right == null) return false;

        boolean leftAns = solve(left.left, right.right);

        boolean rightAns = solve(left.right, right.left);

        return leftAns && rightAns && left.val == right.val;
    }
}
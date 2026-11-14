/*
Given the roots of two binary trees p and q, write a function to check if they are the same or not.

Two binary trees are considered the same if they are structurally identical, and the nodes have the same value.

 

Example 1:


Input: p = [1,2,3], q = [1,2,3]
Output: true
Example 2:


Input: p = [1,2], q = [1,null,2]
Output: false
Example 3:


Input: p = [1,2,1], q = [1,1,2]
Output: false

Intution:

1. Bhai ye ques bhi easy hai but ek cheez hai isme agar click kar gyi to do min me solve ho jaega.
2. Aao intution dekhe:
    a. Sabse pehle tumko ye to pata hi hoga ki ye recursion se lagega.
    b. Abhi socho kya conditions hogi jab tumko ye lagega ki tree identical hai:
        1. Sabse pehle agar p.left me null to q.left me bhi null hona chahiye and same for right, is
            case me current branch ko hum idenitcal bol skte hai.
        2. Abhi agar dono me p.left null hai but q.left null nahi hai ya vice versa and same for right
            that means vo ek identical tree ni hai correct.
        3. Third p.val and q.val equal honi chaiye agar hai to badhiya else false.
    c. Abhi tumko above 3 conditions hi likhni hai.
    d. Ab ek gap tm sabse pehle p.val == q.val ka check likh skte ho and return true kar skte ho, but ye
        galat hoga kyuki tum sirf root ki value check karke return kar re ho.
    e. Correct approach hai:
        1. Sabse pehle base condition, agar dono null p and q to return true.
        2. Dusri base condition agar p || q me se ek null return false.
        3. Abhi do recursion call bhi lagegi left = p.left, q.left and right = p.right, q.right.
        4. Abhi return kar do return left && right && p.val == q.val. Khatam 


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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        return dfs(p, q);
    }

    public boolean dfs(TreeNode p, TreeNode q){
        if(p == null && q == null) return true;
        
        if(p == null || q == null) return false;

        boolean left = dfs(p.left, q.left);
        boolean right = dfs(p.right, q.right);

        return left && right && p.val == q.val;
    }
}
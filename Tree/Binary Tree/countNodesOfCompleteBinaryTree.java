/*
Given the root of a complete binary tree, return the number of the nodes in the tree.

According to Wikipedia, every level, except possibly the last, is completely filled in a complete binary tree, and all nodes in the last level are as far left as possible. It can have between 1 and 2h nodes inclusive at the last level h.

Design an algorithm that runs in less than O(n) time complexity.



Example 1:


Input: root = [1,2,3,4,5,6]
Output: 6
Example 2:

Input: root = []
Output: 0
Example 3:

Input: root = [1]
Output: 1

Intution:

1. Bhai ye ques hai easy but trick hai isme. Ye ques O(n) me to easily ho jata hai.
2. But humko iss ques ko O(n) se kam me krna hai. Abhi vo kese karege aao dekhe.
3. Usse pehle ques smjh lo:
    a. Basically tumko ek complete binary tree diya hai, abhi complete binary tree kya
        hota hai vo dekh lete hai:
        1. Complete binary tree basically ek binary tree hai jiski last level ko chor kar
           baki sare level me jitni nodes honi chahiye utni hoti hai.
        2. Dusra jo last level hota hai vo complete incomplete dono state me ho skta hai.
        3. Abhi teesra ye hai ki jab bhi last level fill hogi complete binary tree ki tab
            vo left to right fill hogi, aisa ni hoga ki right me pehle fill kar diya and
            then left me fill kar rahe hai, vo galat ho jaega.
    b. Abhi ques simple tumse ye puch raha hai ki is complete binary tree me kitni hai
        total.
    c. Joki tum O(n) me to nikal loge, but O(n) se kam me nikalna hai jo ki hoga log n.
4. Aao vahi dekhe ki kese nikaloge:
    a. Bhai dekho ek property dekhte hai:
        i. Humne kaha ki complete binary tree ke last second level tak pura fill hoga agree?
        ii. Abhi last level bhi agar pura fill ho to bhi to ye complete binary tree hoga.
        iii. And ek or cheez humko pata hai ki tree ke har level par agar hum level ko l man
            le to l level par 2^l nodes hoti hai.
        iv. To man lo agar tumko ek complete binary tree diya hai and vo pura complete hai means
            last level bhi, to agar tum left jate jao jab tak null ni milta and right jate jao
               jab tak null ni milta and jate jate level bhi count krte jao.
        v. Agar left level and right level same hai, to kya hum keh skte hai ki tree me 2^leftLevel
            or 2^rightLevel nodes hogi. Agree? Okay.
        vi. To hum yahi property use karege. But tum kahoge man lo pura tree pura complete ni hua
            to, to kya koi ni hum subtree check karege, kya pata vo ho. And agar ni hua to apni
               naive approach 1+left+right.
        vii. But tum ab ques kar skte ho ki man lo koi tree bhi complete ni hua to o(n)
                chali jaegi complexity. Bhai ques hi keh ra hai complete binary tree diya
                hua hai to koi subtree and koi side to zrur hogi complete binary tree.
5. Aao bas isi ko implement krte hai steps dekh lete hai:
    a. Sabse pehle base condition if(root == null) return 0.
    b. Then current root se left ki height and right ki height nikalne ka function likh do.
    c. Abhi jab height aa jae tab check karo if height equal, if yes then return Math.pow(2, leftHeight
    or rightHeight).
    d. Agar equal ni hai to naive approach 1+(leftCountRecursion)+(rightCountRecursion).

Abhi isko complexity hogi:

(logn)^2.

Abhi tum kahoge sqaure kyu, vo isliye kyuki log n time laga height nikalne me and since
humko pata hai do subtree me se ek perfect complete zrur hoga uski node count hum 2^left/right
se nikale de rahe hai.

Hence logn^2.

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
    public int countNodes(TreeNode root) {
        if(root == null) return 0;

        int left = leftHeight(root);
        int right = rightHeight(root);

        if(left == right) return (int)Math.pow(2, left)-1;

        else return 1+countNodes(root.left)+countNodes(root.right);
    }

    public int leftHeight(TreeNode node){
        int height = 0;

        while(node != null){
            height++;
            node = node.left;
        }

        return height;
    }

    public int rightHeight(TreeNode node){
        int height = 0;

        while(node != null){
            height++;
            node = node.right;
        }

        return height;
    }
}
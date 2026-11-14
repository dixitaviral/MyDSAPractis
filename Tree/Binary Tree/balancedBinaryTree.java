/*
Given a binary tree, determine if it is height-balanced.

 

Example 1:


Input: root = [3,9,20,null,null,15,7]
Output: true
Example 2:


Input: root = [1,2,2,3,3,null,null,4,4]
Output: false
Example 3:

Input: root = []
Output: true

Intution:

1. Bhai ye ques basically puch ra hai ki tree balanced hai ya ni.
2. ABhi ye kese pata karege vo aise, ki jitne bhi nodes hai unke subtree ki max dept nikalo 
    dept of left subtree and same for right and then un dono ko minus kar do agar abs diff
    <= 1 hai to vo balanced hai else not balanced.
3. Abhi isko krne ke do tareeke hai:
    1. Sabse pehle start from root node, and height of tree humne already kiya hua hai, to uski
        help se left subtree ki height niklegi then right subtree ki height niklegi.
    2. Abhi left height - right height abs diff > 1 return false. 
    3. Abhi agar <= 1 hai, that means root ke left and right subtree ki height to balanced hai
        but humne baki nodes ke liye check ni kiya.
    4. To hum ek call recursion call krte hai current method me jo ki hai isBalanced, usme hum 
        boolean variables lete hai left and right. 
    5. Left me isBalanced(root.left) call and right me isBalanced(root.right call). Isse hum sari
        nodes ke subtree ko check karege.
    6. Then last me left and right subtree agar true hai to return true else false.
    7. Iski time complexity hai O(n^2), kyu kyuki ek bat tum height nikal rahe ho then tum subtree 
        nodes par jakr unki height nikal rhe ho. To ho gaya na n^2.
    8. Ab aao dekhe isko optimise kese karege.
4. Optimal O(n) solution simple hai.
    1. Hum height of ya dept of binary tree kese nikalte the.
    2. Sabse pehle base condition me if(root == null) to return 0.
    3. Then left call and right call.
    4. Last me return max of left and right + 1(root count).
    5. Abhi last me return krne se pehle socho, ki hamare pas already isme left and right subtree
        ki height mil rahi hai, agar hum isko abs diff nikal kar check kare ki agar > 1 to
        -1 return kar de, kyuki node numbers sare positive hai. And agar <= 1 hi rehti hai to hum 
        return karege vahi max(left, right) + 1.
    6. So main function me agar -1 gaya to return false else return true.
    7. But bhai ek catch hai, Kyuki hum recursion fun ke ander jo ki dept nikal raha hai usme -1
        return kar rahe hai to vo -1 left and right vars jo hai function ke ander usme
        store hoge jakr man lo ek -1 ya dono -1 hue worst case me that means ki tree balanced
        ni hai.
    8. Kehne ka mtlb hai ki koi subtree balanced ni hua to vo apni parent call me -1 return karega
        either in left or right. Agree?
    9. Abhi abs of left-rigth vala chalega to usme agar koi ek -1 hai and ek 0 hai to diff hua
        1 jo ki valid hoga.
    10. To ek check ye lagana hai before finding diff ki agar left ya right me se koi bhi -1 hai
        to vapas return -1 only, jo har parent call ko -1 return karega and ultimately tumhre main
        function call me -1 jaega.
    11. And vaha tum check laga lo ki -1 aaya to false else true.

Khatam
*/

// O(n^2)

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
    public boolean isBalanced(TreeNode root) {
        if(root == null) return true; 

        int leftH = dfs(root.left);
        int rightH = dfs(root.right);

        if(Math.abs(leftH-rightH) > 1) return false;

        boolean left = true;
        boolean right = true;
        
        left = isBalanced(root.left);
        right = isBalanced(root.right);

        return left && right;
    }

    public int dfs(TreeNode root){
        if(root == null) return 0;

        int left = dfs(root.left);
        int right = dfs(root.right);

        return 1 + Math.max(left, right);
    }
}

// O(n)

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
    public boolean isBalanced(TreeNode root) {
        if(root == null) return true; 

        if(dfs(root) == -1) return false;

        else return true;

        // int leftH = dfs(root.left);
        // int rightH = dfs(root.right);

        // if(Math.abs(leftH-rightH) > 1) return false;

        // boolean left = true;
        // boolean right = true;
        
        // left = isBalanced(root.left);
        // right = isBalanced(root.right);

        // return left && right;
    }

    public int dfs(TreeNode root){
        if(root == null) return 0;

        int left = dfs(root.left);
        int right = dfs(root.right);

        if(left == -1 || right == -1) return -1;

        if(Math.abs(left-right) > 1) return -1;

        return 1 + Math.max(left, right);
    }
}
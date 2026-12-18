/*
Given two integer arrays preorder and inorder where preorder is the preorder traversal of a binary tree and inorder is the inorder traversal of the same tree, construct and return the binary tree.



Example 1:


Input: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
Output: [3,9,20,null,null,15,7]
Example 2:

Input: preorder = [-1], inorder = [-1]
Output: [-1]


Intution:

1. Bhai ques easy hai bas kuch baate hai smjhne vali.
2. Sabse pehle tumko agar preorder and in order diya hai ya fir postorder ya inorder diya hai
    to tum uski help se tree bana skte ho. Batauga kese pehle ye rule sun lo.
3. Aisa ni hai ki pre order and post order diya hai to tree banega ni, but usme unique
    single tree possible ni hai multiple trees ban skte hai.
4. Abhi aao dekhte hai ki preorder and inorder diya ho to ek tree kese banaege usse, kese
    pata chalega ki konsi node root konsi left konsi right:
    a. First test case le lete hai aao:
        preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]

    b. Isme dekho, pre order means root left right and inorder means left root right.
    c. To agar hum root man ki information pre order se lele and then same root ko search
        kare inorder me and we know in order me root beech me hota hai and left me left node
        right me right node.
    d. Bas isi property ko use krna hai. Pre order me root sabse pehle print hota hai.
    e. To root node is hisaab se hua 3 correct?
    f. Abhi 3 ko in order me dhundo it is at index 1. that means 0 index hua left and 2 to 4
        index hua right? Agree?
        Tree bana
                                3
                             /     \
                           9      15,20,7
    g. Abhi dekho 9 ke case me further kuch hoga ni kyuki 9 akela hai, to bhai then
        right me same solve karo.

    h. Abhi tumko click hua hoga. But ek dikkat hai isko implement kese kare. Ki pre order se
        hum root ki information lege. And isko recursion se kar skte hai.
    i.  also preorder me sabse pehle root hi aati hai, nested recursion calls me bhi to hum
        subtree jo banege unki root nikal rahe hoga na preorder se, like 3 ke bad 9 hai left
        root.
    j. to agar hum recursion call se vapas aaege to jo index vapas prev par aa jaege, vapas
        hum 9 ko root consider kar skte hai other recursive calls me.
    k. To bhai humko preorder ka index global maintain krna hoga, so that nested recursive calls
        me bhi jo index incremenet ho vo vapas aate waqt reset na ho.


Baki yrr recrusion tumko pata hi hai to itna deep me ni bata ra mai, code se help lelo agar smjh
ni aaya.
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
    Map<Integer, Integer> inordermap = new HashMap();
    int i = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i = 0; i < inorder.length; i++){
            inordermap.put(inorder[i], i);
        }

        return make(preorder, inorder, 0, inorder.length-1);
    }

    public TreeNode make(int preorder[], int inorder[], int start, int end){
        if(start > end) return null;

        int val = preorder[i++];
        int mid = inordermap.get(val);

        TreeNode left = make(preorder, inorder, start, mid-1);
        TreeNode right = make(preorder, inorder, mid+1, end);

        TreeNode root = new TreeNode(val, left, right);

        return root;
    }

}
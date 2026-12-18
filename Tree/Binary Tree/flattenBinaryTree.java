/*
Given the root of a binary tree, flatten the tree into a "linked list":

The "linked list" should use the same TreeNode class where the right child pointer points to the next node in the list and the left child pointer is always null.
The "linked list" should be in the same order as a pre-order traversal of the binary tree.


Example 1:


Input: root = [1,2,5,3,4,null,6]
Output: [1,null,2,null,3,null,4,null,5,null,6]
Example 2:

Input: root = []
Output: []
Example 3:

Input: root = [0]
Output: [0]

Intution:

1. Bhai ye ques dekhne me bohot easy hai but krne me dimaag fat jata hai.
2. Bohot dhyan se krna hai is question ko.
3. Aao intution hi dekhe ques smjhne ke liye easy hai implementation kafi tricky hai, I mean
    hai ekdm seedha but konsi node kis node ko point karegi isme sara khel hai.
4. Dekho bhai logic simple hai. Ques keh raha hai ki pre order travresal ke form me treenode
    ko modify karo and sari nodes ko right me jodo.
5. To simple sa logic hai ki hum ek subtree solve karege theek. Man lo 3 nodes ka subtree hai
    root left and right. Abhi leftLast node jo hogi vo vo left node hogi correct and rightLast
    node hogi vo right node hogi. Ye dono ko return karke current root node recursion call me
    return kar do.
6. Abhi humko simple leftLast node ke right me current root ke right ko dalna hai. Then current
    root node ke right me current root node ke left ko dal do and akhir me current root node
    ke left ko null kar do.
7. Upar ho gaya main logic. Abhi baat aati hai kuch scenarios ki. Now after doing this solution
    prev recursion call me return kya kare.
8. Dekho bro agar dono left and right avaibale hai null ni hai apni current root node ke neeche
    to dekho bro jo current subtree ke upar tree ka right hoga, usko current subtree me jo ki
    abhi flatten ho chuka hai uski last node ke bad point hona chahiye correct?

    For example
                            1
                          /   \
                         2     5
                          \     \
                           3     6
                            \
                             4

     Abhi point 8 me hai above condition ki bat kar ra tha, example dekho to 4 ke bad hi 5 ko
     aana chahiye na. To humko ya to keh lo curren flatten tree ki jo last node hai vo prev
     recursive call me return karni hai that is 4. But agar hum vapas loop karege for finding
     last node of flatten tree to kafi time le lega.

     But instead kya hum ye bol skte hai ki last subtree ki rightLast node hi last node hogi if
     present or not null.

     And agar rightLast node null hui that means humne leftlast ko right me move kiya to vo
     last node ho gyi, to vo return. Abhi man lo dono hi null hai to bhai current root node last
     node return hogi.


     Khatam yahi logic hai ques ka.
9. Bas abhi base condition me null check krke null return kar do.
10. Do call laga do node.right and node.left. Dono neeche last node return karo. Priority hogi
    rightLast node, if not present then second priority leftLast node and both absent then
    root node.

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
    public void flatten(TreeNode root) {
        flattenTree(root);
    }

    public TreeNode flattenTree(TreeNode node){
        if(node == null) return null;

        TreeNode rightMost = flattenTree(node.right);
        TreeNode leftMost = flattenTree(node.left);

        if(leftMost != null){
            leftMost.right = node.right;
            //left most and right most subtree ke last nodes hai
            //jinme dusre subtree ke right ko neeche jodna hai.
            node.right = node.left;
            node.left = null;
        }

        // bhai hamesha rightNode hi current subtree ki last node hogi
        // to priority hamesha rightnode ko agar null ni hai to vo send karo
        // to prev recursion call.
        if(rightMost != null) return rightMost;
        // then agar rightMost null hai that means leftMost could be the lastNode if
        // it is not null
        if(leftMost != null) return leftMost;

        // at the end return node if both are null.
        return node;
    }
}
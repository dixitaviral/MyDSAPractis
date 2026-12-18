/*
Given the root of a binary tree, return the maximum width of the given tree.

The maximum width of a tree is the maximum width among all levels.

The width of one level is defined as the length between the end-nodes (the leftmost and rightmost non-null nodes), where the null nodes between the end-nodes that would be present in a complete binary tree extending down to that level are also counted into the length calculation.

It is guaranteed that the answer will in the range of a 32-bit signed integer.

Example 1:


Input: root = [1,3,2,5,3,null,9]
Output: 4
Explanation: The maximum width exists in the third level with length 4 (5,3,null,9).
Example 2:


Input: root = [1,3,2,5,null,null,9,6,null,7]
Output: 7
Explanation: The maximum width exists in the fourth level with length 7 (6,null,null,null,null,null,7).
Example 3:


Input: root = [1,3,2,5]
Output: 2
Explanation: The maximum width exists in the second level with length 2 (3,2).

Intution:

1. Bhai ye ques hai easy bas ek trick hai jisse isko solve kar skte hai.
2. Sabse pehle to isme tumko smjhna hoga ki max width kya hai.

    aao pehla example lete hai:

                1
              /   \
             3     2
            / \     \
           5   3     9

    Abhi upar vala tree dekho pehla example hai ye, isme max width hogi 4. Abhi tum kahoge kese
    3 hogi sabse neeche vali. But bhai ques ka mtlb hai ki agar koi node missing hai between two
    nodes jese 2 ke neeche vali left side node missing hai but right present hai to hum left count
    karege, ha agar left vali present hoti and right present ni hoti tab hum right vali count ni krte.

 3. Abhi isko krne ka simple tareeka hai jo ki hai BFS, since BFS me ek ek level ka traversal hota hai
    to humko har level ki first and last node ke beech me kitni nodes honi chahiye iska pata lagana hai.
 4. Abhi BFS tak sorted hai but num of nodes between first and last node of a level ye kese pata karoge
    aao dekhe. Upar vaha hi example lete hai:

                1(1)
              /   \
             3(2)  2(3)
            /   \     \
           5(4)  3(5)  9(7)

     Abhi upar notice karo humne level wise traversal par sabko index diya hai starting from 1.
     And unka har node ka relation uske root ke sath kuch aisa hota hai.

     Agar index start hai i=1 se to left node ka count hua 2*i and right node ka count hua (2*i)+1. Chahe
     to upar check kar lo.

     Abhi ek ques aa ra hoga baki sab theek hai 9 ko 6 index milna chahiye 7 kyu mila.
     Iska raaz upar bataya tha mene, ki humko har level ke me first and last node ke beech me
     kitni nodes hogi ye batana hai. To last node se pehle koi node missing bhi hai ya null keh lo
     to usko bhi count karege.

     Upar 2 ki left node missing hai to missing node ka index hua 6 as par left formula 2*i and tabhi
     9 ka index hua 7.


 5. Abhi simple hai lastNode index - first node index of a level + 1 ye max store krte chalo
    mil jaega ans.

 Yahi intution hai. Khatam. Implementation simple hai to khud se lagao and ni lage to neeche solution
   dekh lo.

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
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair> queue = new ArrayDeque<>();

        int level = 1;

        queue.add(new Pair(root, 1));

        int maxWidth = 0;
        int start = -1;
        int end = 0;

        while(!queue.isEmpty()){
            int size = queue.size();//2

            while(size > 0){
                Pair pair = queue.poll();//(2,3)
                TreeNode node = pair.node;//2
                int i = pair.index;//3

                if(start == -1) start = i; // 2

                if(node.left != null) queue.add(new Pair(node.left, 2*i)); //5,4

                if(node.right != null) queue.add(new Pair(node.right, (2*i)+1));// 3,5 , 9, 7

                if(size-1 == 0) end = i;// 7

                size--;
            }

            maxWidth = Math.max(maxWidth, end-start+1); // 0, (1-1+1) = 1
            start = -1;
        }

        return maxWidth;
    }

    record Pair(TreeNode node, int index) {
    }

}

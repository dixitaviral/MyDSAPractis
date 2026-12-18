/*
Given the root of a binary tree, return the zigzag level order traversal of its nodes' values. (i.e., from left to right, then right to left for the next level and alternate between).

 

Example 1:


Input: root = [3,9,20,null,null,15,7]
Output: [[3],[20,9],[15,7]]
Example 2:

Input: root = [1]
Output: [[1]]
Example 3:

Input: root = []
Output: []

Intution:

1. Bhai ques easy hai and almost tum kar bhi loge bas fasoge ek jagah.
2. Agar tum ques dekhte ho to tumko smjh aaega ki pehle left to right print krna hai
    and then right to left aise hi chalta rhega.
3. Ab tumko smjh aaega ki bhai bfs se kar skte hai using queue, but queue me natural left to
    right chalta hai but humko to ek bar right to left bhi chalana hai.
4. To right to left kese karoge. Simple hai List me reverse me add karo ek bar and ek bar
    seedha add kar do like list.add(node.val) and ek bar list.add(0, node.val).
5. Abhi iske liye tumko ek flag lagana pdega jo pehle true hoga and true hone par tum right to
    left means pehle add karo list me and jab tumhra ek level khatam ho uske bad vo flag ko opposite kar do.
6. Abhi level order traversal tumne graph me bhi kiya hai but logic simple hai aao fir se bata du.
7. Sabse pehle root dal do queue me. Abhi while queue not empty vala ek loop chalao and ek temp size
    variable lelo and usme queue.size() store kar do.
8. Size store krne ke bad ek while loop chalao jab tak vo size-- krte krte 0 ni ho jata.
9. Abhi isi while loop me jo node queue me padi hai usko pop kr do and left and right agar null ni hai
    to left and right node add krte jao queue me.
10. Isi ke sath jo node pop ki hai usko ek bar left to right add kro and ek bar right to left.

Bas kHatam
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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Queue<TreeNode> queue = new ArrayDeque();
        List<List<Integer>> ans = new ArrayList();

        if(root == null) return ans;

        queue.add(root);

        boolean flag = true;

        while(!queue.isEmpty()){
            int size = queue.size();

            List<Integer> temp = new LinkedList();

            while(size-- > 0){
                TreeNode node = queue.poll();

                if(node.left != null) queue.add(node.left);
                if(node.right != null) queue.add(node.right);

                if(flag){
                    temp.add(node.val);
                }else{
                    temp.addFirst(node.val);
                }
            }

            if(flag){
                flag = false;
            }else{
                flag = true;
            }

            ans.add(temp);
        }

        return ans;
    }
}
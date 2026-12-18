/*
Given the root of a binary tree, return the level order traversal of its nodes' values. (i.e., from left to right, level by level).



Example 1:


Input: root = [3,9,20,null,null,15,7]
Output: [[3],[9,20],[15,7]]
Example 2:

Input: root = [1]
Output: [[1]]
Example 3:

Input: root = []
Output: []

Intution:

1. Bhai ye ques tum already bohot bar kar chuke ho still bata raha hu kese krna hai.
2. Abhi isme karna ye hai ki ek queue lelo usme root add kar do. Then ek while loop
    lelo jab tak queue empty na ho tab tak chalao.
3. Abhi since ek levelki sari nodes ek hi list me aani chahiye, jiske liye tumko initial while
    loop ke ander queue ka size store krna hoga then while loop chalao
    jab tak vo size 0 na hojae tab tak nodes poll karo queue se then temp list me store karo
    and jab internal while loop se jab bahar aao tab ans list me temp list add krte jao.

4. Akhir me yahi return kar do.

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
    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList();

        if(root == null) return ans;

        Queue<TreeNode> queue = new ArrayDeque();

        queue.add(root);

        while(!queue.isEmpty()){
            int size = queue.size();
            List<Integer> list = new ArrayList();
            while(size-- > 0){
                TreeNode node = queue.poll();

                list.add(node.val);

                if(node.left != null) queue.add(node.left);

                if(node.right != null) queue.add(node.right);
            }

            ans.add(list);
        }

        return ans;
    }
}
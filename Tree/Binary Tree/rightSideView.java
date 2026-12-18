/*
    Given the root of a binary tree, imagine yourself standing on the right side of it, return the values of the nodes you can see ordered from top to bottom.



Example 1:

Input: root = [1,2,3,null,5,null,4]

Output: [1,3,4]

Explanation:



Example 2:

Input: root = [1,2,3,4,null,null,null,5]

Output: [1,3,4,5]

Explanation:



Example 3:

Input: root = [1,null,3]

Output: [1,3]

Example 4:

Input: root = []

Output: []


Intution:

1. Bhai ques easy hai bas intution click honi chahiye.
2. Right side view basically return karna hai, abhi right side view hota kya hai
    ye tumko ques dekh kar smjh aa jaega. Fir bhi dekho agar tum tree ko right side
    dekhoge to kon kon si nodes dikhegi vo return karni hai,
3. Man lo root se right me 2 nodes hai and left 3 hai. To right me root + right ki
    do nodes and then left me first 2 nodes to chup jaegi bachi 3rd vali vo dikhegi.
4. Abhi logic simple hai hum pehle bhi verical level order traversal me apply kar chuke
    hai, aao dekhe:
    a. Bhai tum bas itna smjho jese jese hum neeche jaege vese vese depth badhegi.
    b. To agar tum dept count krte hue pehle right ki nodes consider karo.
    c. Then left ki nodes consider karo lekin left ki node tabhi consider hogi, jab
        uss left ke corresponding koi right node hogi ya uske upar hogi.
    d. Kyuki uske corresponding koi node hui to left node consider hi ni hogi.
    f. To ab scene ye hai ki mst recursion chalao base case me return kar do if root
        == null.
    g. Abhi humko ek ans list pass krni pdegi jisme hum node.val add karege, but add
        tab hi hoga jab prev maxRow ya maxDept ki value current row+1 se kam hogi.
        Kyuki agar kam ni hai that means hum uss dept tak already ja chuke hai.
    h. iske bad simple left recursion and right recursion with row+1. Also usse pehle
        maxRow update karo with max(row+1, maxRow). Also maxRow ko -1 se start krna
        else dikkat hogi root node ke time par.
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
    int maxRow = -1;
    public List<Integer> rightSideView(TreeNode root) {
        if(root == null) return new ArrayList();

        List<Integer> ans = new ArrayList();
        // ans.add(root.val);

        solve(root, 0, ans);

        return ans;
    }

    public void solve(TreeNode root, int row, List<Integer> ans){
        if(root == null) return;

        if(row+1 > maxRow){
            ans.add(root.val);
        }

        maxRow = Math.max(row+1, maxRow);

        solve(root.right, row+1, ans);

        solve(root.left, row+1, ans);
    }
}
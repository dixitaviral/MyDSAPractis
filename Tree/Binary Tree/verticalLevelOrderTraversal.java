/*
    Given the root of a binary tree, calculate the vertical order traversal of the binary tree.

For each node at position (row, col), its left and right children will be at positions (row + 1, col - 1) and (row + 1, col + 1) respectively. The root of the tree is at (0, 0).

The vertical order traversal of a binary tree is a list of top-to-bottom orderings for each column index starting from the leftmost column and ending on the rightmost column. There may be multiple nodes in the same row and same column. In such a case, sort these nodes by their values.

Return the vertical order traversal of the binary tree.

 

Example 1:


Input: root = [3,9,20,null,null,15,7]
Output: [[9],[3,15],[20],[7]]
Explanation:
Column -1: Only node 9 is in this column.
Column 0: Nodes 3 and 15 are in this column in that order from top to bottom.
Column 1: Only node 20 is in this column.
Column 2: Only node 7 is in this column.
Example 2:


Input: root = [1,2,3,4,5,6,7]
Output: [[4],[2],[1,5,6],[3],[7]]
Explanation:
Column -2: Only node 4 is in this column.
Column -1: Only node 2 is in this column.
Column 0: Nodes 1, 5, and 6 are in this column.
          1 is at the top, so it comes first.
          5 and 6 are at the same position (2, 0), so we order them by their value, 5 before 6.
Column 1: Only node 3 is in this column.
Column 2: Only node 7 is in this column.
Example 3:


Input: root = [1,2,3,4,6,5,7]
Output: [[4],[2],[1,5,6],[3],[7]]
Explanation:
This case is the exact same as example 2, but with nodes 5 and 6 swapped.
Note that the solution remains the same since 5 and 6 are in the same location and should be ordered by their values.
 

Intution:

1. Bhai ye ques ke rule agar smjh aa gaye tumko to kar le jaoge, to pehle aao rule smjhe:
    a. Ques keh ra hai vertical level order traversal karo. Mtlb ki leftmost node sabse pehle
        then uske bad vali node usse pehle. Jo nodes ek hi level par hai vo same list me aaegi.
    b. Abhi scene hai ki ques keh ra hai sorting bhi karo, and ab kahoge sorting kiski. To 
        sorting krni hai humko list me jitne number ya node.val hoge uski. 
    c. but sorting ka bhi rule hai, usse pehle ye smjho nodes kese ek hi list me aa skti hai:
        1. Nodes ek hi list me tabhi aaegi jab vertically same path me aae. Abhi iss vertical
            same path me multiple nodes bhi aa skti hai neeche dekho kese
                            1
                           /  \
                          2    3
                         / \  / \
                        4  5 6   7

            Ab upar dekho jo 5 and 6 hai vo 1 root ke sath aaega ye rule hai bhai 
            .
         To 1,5,6 vali jo list hai vo sort krni hai. To ye same vertical path(column) me aaegi.
        2. Abhi ye socho ki kuch nodes aisi bhi hogi jo same vertical path me to hogi, but
            level me kuch upar hogi kuch neeche. To ye sari aaegi to same list me kyuki same
            column me hai, but jo level me upar hai vo pehle aaegi and jo level me neeche hai
            vo neeche aaegi.
    d. Ye rule hai.
2. Abhi iski intution bohot simple hai bas thora dhyan do smjh aa jaegi:
    a. Man lo tree ek matrix me hai jisme row index negative bhi ho skta hai.
    b. Abhi man lo root node 0,0 par hai to left node ek row neeche and ek column left me hogi
        root se and same for right node ek row neeche and ek column right me.
        to ye bana left node at 0+1, 0-1 and right node 0+1, 0+1. Agree?
    c. Abhi upar jo rule mene bataye usme mene bola tha ki jo node same vertical path me aaegi
        vo node.val ek hi list me add hoge to vo vertical path is nothing but column.
    d. Abhi iske bad mene bola tha ki same vertical path but diff level means row. To vo aaegi
        to same list me, but per row jitne bhi numbers hoge vo apne me sort hoge and list
        me pehle aaege. let's say col = 0, row = 1 nodes = 3,4 and row = 2 nodes = 1,2
        to list banegi 3,4,1,2. 
    e. Abhi baat aati hai isko karege kese aao dekhe simple hai.
    f. Abhi tak tumko thora thora idea mil raha hoga ki humko map use krna pdega for storing
        col nodes and row nodes. But map me banae kese.
    g. Abhi socho ek col me multiple row ho skti hai and un multiple row ko tumko row num ke
        according sort krna pdta hai. Then un rows me multiple nodes ho skti hai jinko 
        sort krna hai.
    h. Abhi map kuch aisa banega Map<Integer(col), TreeMap<Integer, PriorityQueue<Integer>>> map
        = TreeMap();
    i. Kahoge tree map kyu kyuki humko col wise means sabse chota column vala number pehele
        aana chahiye ek list me. Then inside treemap for sorting rows and priority queue isliye
        kyuki node.val bhi to sort krna hai.
    j. Abhi bhai tumko simple recursion chalana hai sabse pehle left most node ka col and row 
        store karo and then right me traverse karoge. Base condition means node null ho jae
        to return.
    k. Ek cheez hai jo map me store karoge vo aise karna ki left call and right call ke beech me
        aae.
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
    Map<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap();

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> ans = new ArrayList();

        solve(root, 0, 0);

        // 
        for(Map.Entry<Integer, TreeMap<Integer, PriorityQueue<Integer>>> entry : map.entrySet()){
            List<Integer> temp = new ArrayList();

            for(Map.Entry<Integer, PriorityQueue<Integer>> nestedEntry : entry.getValue().entrySet()){
                while(!nestedEntry.getValue().isEmpty()) temp.add(nestedEntry.getValue().poll());
            }

            ans.add(temp);
        }

        return ans;
    }

    public void solve(TreeNode node, int row, int col){
        if(node == null) return;

        // left call
        solve(node.left, row+1, col-1);

        map.computeIfAbsent(col, k -> new TreeMap<>())
            .computeIfAbsent(row, i -> new PriorityQueue<>())
            .add(node.val);
        
        // right call
        solve(node.right, row+1, col+1);
    }
}
/*
Given the root of a binary tree, the value of a target node target, and an integer k, return an array of the values of all nodes that have a distance k from the target node.

You can return the answer in any order.



Example 1:


Input: root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
Output: [7,4,1]
Explanation: The nodes that are a distance 2 from the target node (with value 5) have values 7, 4, and 1.
Example 2:

Input: root = [1], target = 1, k = 3
Output: []


Constraints:

The number of nodes in the tree is in the range [1, 500].
0 <= Node.val <= 500
All the values Node.val are unique.
target is the value of one of the nodes in the tree.
0 <= k <= 1000

Intution:

Solution dekh kar darna ni hai bohot easy hai bas code bada lag raha hoga

1. Bhai dekho ye ques hai simple but sirf ek dikkat hai, aao dekhe kya dikkat hai.
2. Dekho bhai kisi node se neeche jitne nodes hai at distance k vo to simple hum dfs se pata kar skte hai
    but bat aati hai iss ques me humko jo rasta through current target node se parent node ki taraf
    jata hai upward us way ko bhi consider krna hai apne ko.
3. Abhi since treenode jo hoti hai vo doubly ni hoti to parent se child ja skte ho but child to parent
    ni ja skte.
4. To fir karege kese, ekdm simple hai yrr. Aao dekhe:
    a. Sabse pehle ek map bana lo parent map. Abhi iske child to parent relation me node store kar lo.
        Joki DFS se ho jaega, abhi kese hoga vo ni batauga. Ni smjh aa ra solution dekh lo neeche.
    b. Then dusri recursion chalao and tree me dfs ki help se target node dhund lo. Ye bhi simple
        hai dfs se ho jaega, ni smjh aa ra neeche dekho.
    c. Abhi third point me hum bfs krna hai from target node. Aao dekhe:
        a. Sabse pehle queue me target node add kar do, ek pair class bana lo jisme node and node distance
            from target node hoga, isi pair class ko queue me store karo. Pehli bar target store hoga queue me
            with 0 distance.
        b. Abhi second me simple queue se poll karo and check karo ki agar pair ki distance k ke barabar hai
            that means vo node ans node hai to usko list me add karo.
        c. Fir msst check laga lo ki dis of current node +1 <= k hai tabhi queue me node push karo.
        d. Iske bad current node se hum kaha kaha ja skte hai left node right node and parent node.
        e. Abhi ek visited set bhi maintain krna pdega jo bataega ki node already process kar chuke hai
            to dobara process mat karo.
        f. Visited isliye kyuki hum upar se neeche ke sath sath child to parent bhi visit kar rahe hai
            jisme nodes re-occur ho skti hai.
        g. Abhi simple hai agar left not null hai and visited ni hai left push karo with dis+1.
        h. Similarly for right, push karo with dis+1. And at last parent map se parent push karo agar
            already visited ni hai to with dis+1.
        i. Bas fir jab queue empty jo jae to khatam loop and ans list return kar do ho gaya.
*/


/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> list = new ArrayList();

        Set<TreeNode> visited = new HashSet();

        TreeNode tar = find(target, root);

        if(tar == null) return list;

        Map<TreeNode, TreeNode> map = new HashMap();

        createMap(root, map);

        Queue<Pair> queue = new ArrayDeque();

        queue.add(new Pair(tar, 0));

        visited.add(tar);

        while(!queue.isEmpty()){
            int size = queue.size();

            while(size-- > 0){
                Pair pair = queue.poll();

                TreeNode node = pair.node();
                int dis = pair.dis();

                if(dis == k) list.add(node.val);

                if(dis+1 <= k){
                    if(node.left != null && !visited.contains(node.left)){
                        queue.add(new Pair(node.left, dis+1));
                        visited.add(node.left);
                    }


                    if(node.right != null && !visited.contains(node.right)){
                        queue.add(new Pair(node.right, dis+1));
                        visited.add(node.right);
                    }


                    if(map.containsKey(node) && !visited.contains(map.get(node))){
                        queue.add(new Pair(map.get(node), dis+1));
                        visited.add(map.get(node));
                    }

                }
            }
        }

        return list;
    }

    public TreeNode find(TreeNode target, TreeNode root){
        if(root == null) return null;

        if(root == target) return root;

        TreeNode left = find(target, root.left);

        TreeNode right = find(target, root.right);

        if(left == null && right == null) return null;

        if(left != null) return left;

        return right;
    }

    public void createMap(TreeNode node, Map<TreeNode, TreeNode> map){
        if(node == null) return;

        if(node.left != null)
            map.put(node.left, node);
        if(node.right != null)
            map.put(node.right, node);

        createMap(node.left, map);
        createMap(node.right, map);
    }
}

record Pair(TreeNode node, int dis){}
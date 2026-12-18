/*
    You are given an array of k linked-lists lists, each linked-list is sorted in ascending order.

Merge all the linked-lists into one sorted linked-list and return it.



Example 1:

Input: lists = [[1,4,5],[1,3,4],[2,6]]
Output: [1,1,2,3,4,4,5,6]
Explanation: The linked-lists are:
[
  1->4->5,
  1->3->4,
  2->6
]
merging them into one sorted linked list:
1->1->2->3->4->4->5->6
Example 2:

Input: lists = []
Output: []
Example 3:

Input: lists = [[]]
Output: []

Intuition:

1. Bhai isko krne ke vese to brute force bohot hai but sabse optimal batata hu mai tumko.
2. Isme karo ye tum ki ek lelo priorityqueue usme sare numbers add kar do and then jab tak priority queue empty na jao
    tab tak nayi node banao and value assign krte raho. End me isi linkedlist ki root node return kar do ho gaya. Abhi isi complexity
    aaegi tumrhi n log n. n for inserting elements in pq and log n for sorting.
3. Dusra hai tum integer mat insert karo instead head node insert karo and head nodes ki value compare hoge sabse choti value poll hogi
    node banao and value add karo. Abhi kya karo jo node poll ki hai uska next queue me dal do. Idea smjh aaya hoga. Isse complexity tmhri
    order of N log K ho jaegi kyuki pq me ek time par sirf k elements hoge kyuki K list hai.

*/

// Optimal hi likhi hai

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> queue = new PriorityQueue<>((a,b) -> a.val-b.val);

        for(ListNode node : lists){
            if(node != null){
                queue.add(node);
            }
        }

        ListNode root = null;
        ListNode temp = null;

        while(!queue.isEmpty()){
            ListNode node = queue.poll();
            if(root == null){
                root = new ListNode(node.val, null);
                temp = root;

            }
            else{
                temp.next = new ListNode(node.val, null);
                temp = temp.next;
            }

            if(node.next != null){
                queue.add(node.next);
            }

        }

        return root;
    }
}
/*
Given the head of a linked list, remove the nth node from the end of the list and return its head.

 

Example 1:


Input: head = [1,2,3,4,5], n = 2
Output: [1,2,3,5]
Example 2:

Input: head = [1], n = 1
Output: []
Example 3:

Input: head = [1,2], n = 1
Output: [1]

Intution:

1. Bhai ye ques bhi easy hai and slow and fast mving pointer se hi hoga.
2. Isme kya karo tum sabse pehle ek dummy node bana do and usko next head ko bana do.
3. Ab isi dummy linkedlist par fast pointer chalao jab tak n = 0 ni ho jata.
4. Jab n = 0 ho jae tab slow pointer and fast pointer bhi chalao ek ek pointer vapas se.
    jab tak fast null ni ho jata
5. Jese hi fast null hoga tab slow.next = slow.next.next kar do and dummy.next return kar do.

Khatam
*/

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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head.next == null && n == 1) return null;
        ListNode temp = new ListNode(0);
        
        ListNode slow = temp;
        ListNode fast = temp;

        temp.next = head;

        while(n != 0){
            fast = fast.next;
            n--;
        }

        while(fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;

        return temp.next;
    }
}
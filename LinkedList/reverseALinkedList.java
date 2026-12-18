/*

Given the head of a singly linked list, reverse the list, and return the reversed list.

 

Example 1:


Input: head = [1,2,3,4,5]
Output: [5,4,3,2,1]
Example 2:


Input: head = [1,2]
Output: [2,1]
Example 3:

Input: head = []
Output: []

Intution:

1. Bhai ye ques dekh kar tum bologe ki bhai simple recursion ka ques hai kar luga.
2. Aur tum almost kar jaoge but main condition me fasoge to yaad kar lo acche se.
3. Dekho bhai sabse pehle recursion start krna hai and tumko recurse karna hai jab tak head.next
    null na mile jab mile to head return, isko ek node variable me store kar lo.
4. Chalo bhai ab tum kahoge ki simple hai prev call ka param variable jo hai usko 3rd point ke
    node.next me dalo and bohot sochoge to bhai temp.next hoga vo abhi bhi node ko point kar ra
    hoga na to usko null kar do and return node last me.

    Bhai galat hai kar mat dena ye. Aao dikhau kese:

    1->2->3->null

    Theek

    Abhi last me chalte hai jab 3.next == null hua to 3 return
    node = 3
    cur temp = 2

    tumko bola node.next = temp

    to kya hua 

    3->2

    then tumne bola temp.next = null

    3->2-> null

    abhi return node

    coming to 1 call

    node = 3
    cur temp = 1

    node.next = temp

    bhai hua 3->1 and then temp.next = null
    3->1->null. 2 kaha gaya bhai.

5. Abhi correct approach dekhte hai node lekr aa gye last vali vaha tak sab theek.
6. Uske bad me ye karo temp.next.next = temp

    mane 3 node return hui 2 vali call par hai
    node = 3
    temp = 2

    humne kiya temp.next.next = temp.

    mtlb 2->3-> == 2;

    but isse cycle ban jaegi to temp.next = null.

    abhi 3->2-> null

    return kya karna hai node only that is 3.

    abhi 1 vali call me aa gye

    node = 3.
    temp = 1.

    temp.next.next = temp.

    mtlb 1->2-> = 1. and temp.next = null.

    to 2->1-> null. And 2 ko already 3 point kar raha hai to 

    at the end return node jo ki abhi bhi 2 hai.

    ye logic hai bhai smjha.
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
    public ListNode reverseList(ListNode head) {
        if(head == null) return head;
        ListNode temp = head;

        return reverse(temp);
    }

    public ListNode reverse(ListNode temp){
        if(temp.next == null) return temp;

        ListNode node = reverse(temp.next);

        temp.next.next = temp;
        temp.next = null;

        return node;
    }
}
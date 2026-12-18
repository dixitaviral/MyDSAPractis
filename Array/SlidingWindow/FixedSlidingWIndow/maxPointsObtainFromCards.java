/*
There are several cards arranged in a row, and each card has an associated number of points. The points are given in the integer array cardPoints.

In one step, you can take one card from the beginning or from the end of the row. You have to take exactly k cards.

Your score is the sum of the points of the cards you have taken.

Given the integer array cardPoints and the integer k, return the maximum score you can obtain.

 

Example 1:

Input: cardPoints = [1,2,3,4,5,6,1], k = 3
Output: 12
Explanation: After the first step, your score will always be 1. However, choosing the rightmost card first will maximize your total score. The optimal strategy is to take the three cards on the right, giving a final score of 1 + 6 + 5 = 12.
Example 2:

Input: cardPoints = [2,2,2], k = 2
Output: 4
Explanation: Regardless of which two cards you take, your score will always be 4.
Example 3:

Input: cardPoints = [9,7,7,9,7,7,9], k = 7
Output: 55
Explanation: You have to take all the cards. Your score is the sum of points of all cards.

Intution:

1. Bhai ye ques dekh kar tumko ye smjh aa jaega ki kuch maxSum of subarray size k hai ye lekin
    ek scene hai isme ki tumko elements left and right se consecutively uthane hai. Beech se
    ni utha skte.
2. To bhai isko krna kese hai aao dekhe:
    1. Sabse pehle to simple leftSum nikal lo of first k number. Usko max me store kar do.
    2. Abhi dekho tumne leftSum me already k number ka sum nikal liya hai abhi agar tumko right
        se number consider krne hai to leftsum me se numbers minus krne padega tabhi rightSum me
        right se number add kar paoge. Agree?
    3. To bas while loop chala do and ek pointer lelo kyuki leftSum tumko k-1 index tak kiya tha
        to pointer ko k-1 bana do and jab tak vo pointer -1 na ho jae that means jab tak 0th
        index vala number minus na ho jae from leftSum tab tak chalao.
    4. Sath hi sath right se numbers add krte chalo in rightSum variable and ek ek krke leftSum+rightSum
        karte jao and max store krte jao.
    5. last me max return kar do.
*/

class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int ans = 0;

        int leftSum = 0;
        int rightSum = 0;
        // leftSum me 0 to k-1 tak sum kar lo.
        for(int i = 0; i < k; i++){
            leftSum += cardPoints[i];
        }

        int max = 0;

        max = Math.max(leftSum, max);
        
        int i = cardPoints.length-1;

        int j = k-1;

        // leftSum se ek ek minus kar do starting from k-1 
        // rightSum me right se add krte raho
        // max store krte jao
        while(j != -1){
            rightSum += cardPoints[i];

            leftSum -= cardPoints[j];

            max = Math.max(max, leftSum+rightSum);

            j--;
            i--;
        }

        return max;
    }
}
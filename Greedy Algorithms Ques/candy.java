/*
There are n children standing in a line.

Each child is assigned a rating value given in the integer array ratings.

You are giving candies to these children subjected to the following requirements:

Each child must have at least one candy.
Children with a higher rating get more candies than their neighbors.
Return the minimum number of candies you need to have to distribute the candies to the children.

 

Example 1:

Input: ratings = [1,0,2]
Output: 5
Explanation: You can allocate to the first, second and third child with 2, 1, 2 candies respectively.
Example 2:

Input: ratings = [1,2,2]
Output: 4
Explanation: You can allocate to the first, second and third child with 1, 2, 1 candies respectively.
The third child gets 1 candy because it satisfies the above two conditions.

Intution:

1. Bhai mere aaj seekhege ye candy ques kya hai and kese lagana hai.
2. Sabse pehle ques smjh:
    a. Ques me ek array diya hai jisme har bacche ki ratings di hai and ques keh ra hai:
        1. Har bacche ke pas min ek candy to honi hi chahiye.
        2. Agar ek bacche ke neighbours ki rating kam hai to current bacche ke pas zada candy honi chahiye.
3. Abhi isko calculate krna ekdm simple hai:
    a. Sabse pehle ek array lelo candy nam ka and usko 1 se initialize kar do kyuki sabke pas min
        1 candy to rahegi hi.
    b. Abhi ek for loop chala i = 1 to n-1 tak and leftwards rating check krte chalo ki ratings[i-1] <
        ratings[i] to candy[i] = candy[i]+1 kar do.
    c. Abhi ek or for loop chalao from i = n-1 to > 0. Abhi isme check krna hai agar ratings[i-1] > 
        ratings[i]. Is case me ratings[i-1] = Math.max(candy[i-1], candy[i]+1);
    d. Abhi tum puchoge ye max vax kya laga diya c point me. vo isliye bhai kyuki from left to
        right humne sare index ke liye calculate kar diya hai. To humko maintain karna hai vo bhi
        agar direct likh dete candy[i-1] = candy[i]+1. to kya pata ratings[i-2] vala rating hoti
        vo rating[i-1] se choti hoti and i-1 par already usse bada number store hota, but tum candy[i]+1
        se override kar dete.
    e. Tabhi simply check karo konsa max hai vo rakho.

Khatam.
*/

class Solution {
    public int candy(int[] ratings) {
        int candy[] = new int[ratings.length];

        int n = ratings.length;

        Arrays.fill(candy, 1);

        for(int i = 1; i < ratings.length; i++){
           if(ratings[i-1] < ratings[i]){
                candy[i] = candy[i-1]+1;
           }
        }

        for(int i = n-1; i > 0; i--){
            if(ratings[i-1] > ratings[i]){
                candy[i-1] = Math.max(candy[i-1], candy[i]+1);
            }
        }
        
        int sum = 0;

        for(int num : candy){
            sum += num;
        }
       
        return sum;
    }
}
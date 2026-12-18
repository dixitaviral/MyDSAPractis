/*
Given an integer n, break it into the sum of k positive integers, where k >= 2, and maximize the product of those integers.

Return the maximum product you can get.



Example 1:

Input: n = 2
Output: 1
Explanation: 2 = 1 + 1, 1 × 1 = 1.
Example 2:

Input: n = 10
Output: 36
Explanation: 10 = 3 + 3 + 4, 3 × 3 × 4 = 36.

Intution:

1. Bhai ye ques easy hai but tricky bhi hai, aao seedha intution smjhte hai:
    a. Sabse pehle hum ek number ka example le lete hai usse smjhege theek?
    b. chalo to humne number le liye 5 and abhi humko 5 ko do ya do se zada numbers me todna hai
        and agar ki unka sum 5 rahe but product un sare tode gye combinations me se sabse zada ho.
    c. Abhi todna to easy hai but max product kese nikale aao dekhte hai. Sabse pehle man lo humne
        5 ko tod diya 1,4 me, 1,4 ke alava 5 tut skte hai 3,2 me smjhe. But hum 1,4 ko track krte hai.
    d. Jinka mila kar product hua 4 but 1,4 me 4 further or break ho skta hai, to isko vapas to do
        ab 4 tutega 1,3 2,2 right abhi isme se 3 and 2 vapas se tut skta hai.
    e. And tab tak tutega jab tak 1 ni ho jata.
    f. To pattern dekh rahe ho, hum DFS krke 1 tak jana hai, then ek number jitne number se tuta hai
        un sabka max product return krna hai.
    g. For example 1,4 1*4 or 1*(2*2) or 1*(3*1) right. To humko ye dekhna hai ki 4 max hai ya fir
        4 ko tut kar jo product banaege vo max hai. Dono ke max se current 1 ko multiple kar do.
    h. Idea mil raha hoga. To isko aise hi karna hai recursion chalao using for loop from i = 1 to
        i < n tak. Ander do variables track karo ek ans jo i * max(n-i, solve(n-i)) solve karega and
        dusra max product value store karega.
    i. Then isi max product ko loop ke bahr return kar do.
    j. Base condition rakho if(n <= 1) return 1;
    k. Isme 1d dp lagegi and us dp ka mtlb hoga ki current index ko kese tode hum ki max product aae.
Khatam.


*/

class Solution {
    public int integerBreak(int n) {
        int dp[] = new int[n+1];

        Arrays.fill(dp, Integer.MIN_VALUE);

        return solve(n, dp);
    }

    public int solve(int n, int dp[]){
        if(n <= 1) return 1;

        if(dp[n] != Integer.MIN_VALUE) return dp[n];

        int ans = 1;
        int res = Integer.MIN_VALUE;

        for(int i = 1; i < n; i++){
            ans = i * Math.max(solve(n-i, dp), (n-i));

            res = Math.max(ans, res);
        }

        return dp[n] = res;
    }
}
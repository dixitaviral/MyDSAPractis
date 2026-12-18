/*
You are given two 0-indexed integer arrays, cost and time, of size n representing the costs and the time taken to paint n different walls respectively. There are two painters available:

A paid painter that paints the ith wall in time[i] units of time and takes cost[i] units of money.
A free painter that paints any wall in 1 unit of time at a cost of 0. But the free painter can only be used if the paid painter is already occupied.
Return the minimum amount of money required to paint the n walls.



Example 1:

Input: cost = [1,2,3,2], time = [1,2,3,2]
Output: 3
Explanation: The walls at index 0 and 1 will be painted by the paid painter, and it will take 3 units of time; meanwhile, the free painter will paint the walls at index 2 and 3, free of cost in 2 units of time. Thus, the total cost is 1 + 2 = 3.
Example 2:

Input: cost = [2,3,4,2], time = [1,1,1,1]
Output: 4
Explanation: The walls at index 0 and 3 will be painted by the paid painter, and it will take 2 units of time; meanwhile, the free painter will paint the walls at index 1 and 2, free of cost in 2 units of time. Thus, the total cost is 2 + 2 = 4.

Intution:

1. Bhai ye ques kafi easy hai bas padhne me smjh ni aata to aao pehle ques smjhte hai fir solution dekhege.
2. Dekho bhai ques keh ra hai tmhre pas do painter hai ek paid and ek uppaid. And jitni cost and time ki size hai
    utni walls di hai and cost and time diya gaya hai paid painter ka.
3. Ki paid painter cost[i] cost me and time[i] time me ith wall paint karega. Jabki free painter kisi bhi wall ko
    sirf 1 din me paint kar dega vo bhi free.
4. Bas ek issue hai, free painter ki conditions hai kuch:
    a. Jab paid painter already occupied hoga tabhi free painter wall paint karega.
    b. Jitne time ke liye paid painter occupied hai utne hi time ke liye free painter
        wall paint karega.
5. I hope ques smjh aa gaya hoga, ab aao intution dekhte hai.
    a. Dekho bhai ye simple recursion and dp ka ques hai.
    b. Sabse pehle ek intution dekhte hai, since ye 0 1 knapsack ques hai to take and not ta ke vala
        logic lagega.
    c. To tum pehle ye smjho ki man lo pehli wall paid painter se humne paint karvai, now we are eligible
        ki free painter se bhi wall paint karvae, to jese 0th wall paid painter se paint karvai.
    d. Abhi 0th wall ne cost[0] liya and time[0] liya, abhi time[0] jitne time me hi free painter dusri walls paint
        kar skta hai, agree?
    e. To agar hum recursion function me number of walls pass kar de jo ki simply cost.length hogi. And as per our
        previous logic jo paint vali call hogi usme hum cost[i] + solve(idx+1, n(no of walls) - 1(ye isliye kyuki current 1 wall already paid painter paint
        kar ra hai) - time[i] (itne time ke liye paid painter occuipied hai to time[i] walls free painter paint karega).
    f. I hope smjh aaya hoga. Ab baat krte hai base condition ki:
        a. Dekho bhai hum sabse pehle ye check karege ki agar walls painted that n if it is <= 0 that means all walls are painted and
           it's a valid case to 0 return kar do.
         b. Dusri condition aati hai ki agar walls still left that means n > 0 and array overflow ho gaya to invalid case ho jaega
            to uss case me return IntMAX.
     g. Par yrr agar invalid case me int max return hoga and cost[i] hum already add kar rahe hai to vo overflow ho jaega int to
        uske liye recursive call alag se call kar do without adding cost[i] and agar uss call ne int max return kiya hai to paint
        ki value int max kar do else cost[i] + recursive call output.
     h. Second case me simple not paint case jo ki hoga idx+1, remaining walls.
     i. Last me return min of paint and not paint.
6. Abhi isme dp lagane ke liye i and n par lagegi dp to vo laga do, khatam.
*/

class Solution {
    public int paintWalls(int[] cost, int[] time) {
        int dp[][] = new int[cost.length+1][cost.length+1];

        for(int arr[] : dp){
            Arrays.fill(arr, -1);
        }

        return solve(cost, time, 0, time.length, dp);
    }


    public int solve(int cost[], int time[], int i, int n, int dp[][]){
        if(n <= 0) return 0;

        if(i >= cost.length) return Integer.MAX_VALUE;

        if(dp[i][n] != -1) return dp[i][n];

        int next = solve(cost, time, i+1, n-1-time[i], dp);

        int paint = next == Integer.MAX_VALUE ? Integer.MAX_VALUE :
                cost[i] + next;

        int notPaint = solve(cost, time, i+1, n, dp);

        return dp[i][n] =  Math.min(paint, notPaint);
    }
}

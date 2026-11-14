/*
You are given a 0-indexed array of integers nums of length n. You are initially positioned at index 0.

Each element nums[i] represents the maximum length of a forward jump from index i. In other words, if you are at index i, you can jump to any index (i + j) where:

0 <= j <= nums[i] and
i + j < n
Return the minimum number of jumps to reach index n - 1. The test cases are generated such that you can reach index n - 1.

 

Example 1:

Input: nums = [2,3,1,1,4]
Output: 2
Explanation: The minimum number of jumps to reach the last index is 2. Jump 1 step from index 0 to 1, then 3 steps to the last index.
Example 2:

Input: nums = [2,3,0,1,4]
Output: 2

Intution:

1. Bhai ye ques jump game jesa hai but diff sirf itna hai jump game me humko ye batana tha ki 
    last index of array tak pohoch skte hai ya ni.
2. Is ques me humko ye batana hai ki kitne min jumps me hum last index tak pohoch skte hai. Also ques
    ye keh raha hai ki bhai sare test cases aise banae gye hai jo humko last index
    tak pohochaege hi.
3. To bhai again jump game jese isko bhi krne ke do tareeke hai, to aao intution dekhe:
    1. Less Optimal approach recursion + dp;
        a. Isme basically tumko krna ye hai ki ek recursive solution likhna hai.
        b. Abhi recursive solution karege kese. Dekho bhai jump game me hum 0th index se start krte
            and ander ek for loop chalate the.
        c. Abhi for loop ki range kya thi man lo for loop ka index hai j to j chalega from j = 1 se lekr
            j <= nums[i] tak. Aisa kyu, aao smjhe.
        d. Man lo tum 0 index par ho and hum pehla test case lele. And Hamara logic se hai ki current
            index se hum kin possible indexes tak ja skte hai and ye to agree karoge current se jitne
            possible index reachable hai vo sare consecutive hi hoge.
        e. to agar tum for loop chalate ho from 1 -> nums[i] and start index ki jump value hai 2
            to hum do bar jump kar skte ho. And next index par jane ke liye tumko current index + j(a jump
            from nums[i]. Mtlb nums[i] = 2. top j ki value hui pehle 1 to 1 bar jump krege and 1 index
            par pohochege) right?
        f. Aise hum sare possible indexes from current index traverse karege and base case me agar i >=
            nums.length-1 hua to return true vahi se.
        g. Abhi ek ques puchoge ki j = 1 hi kyu 0 kyu ni? Vo isliye bhai kyuki agar kisi index ki value
            0 hui means hum uske aage kud hi ni skte to possible jump value min 1 hi hogi na. 
        h. Abhi ye jump game ka recursive logic tha, but humko chahiye ki min jumps pata chale.
            to bhai min jumps ke liye kuch tweak krna padega. 
        i. Ek or jumps variable pass kar do, recursive function me and and for loop ke ander 
            recursion call me jump+1 krte jao jese i+j kr re hai. 
        j. Also ek min variable lelo jisme min of all recursive return value store krke return karo.
        k. Also isme since humko int return krna hai to base case me true ya false ni balki jump return
            krna hoga.
        l. Baki ye solution ho gaya abhi isme do state hai jump and index. Inki dp banegi to solution
            o(n^2) ho jaega.
        m. Khatam ye solution.
    Par bhai n^2 bhi zada hai to isko kam me krna padega. Aao dekhe kese:

    2. O(n) solution:
        a. Pehle logic smjhte hai fir implementation par jaege:
            ye array le lete hai: [2,3,1,1,4]
            index = 0;

            Abhi dekho index 0 se hum 2 jumps le skte hai that is index 1 and 2. 
            To 0th index se hum leftRange = 1 and rightRange = 2. Correct?
            
            Chalo abhi index = 1.
            To fir nums[1] = 3 hai means hum 3 jump max le skte hai right?
            To possible jumps kya hui index wise: 2,3,4.
            But but 2 index agar tum nums[1] = 3 jo hai, usme karoge
            to bhai repeated work ni hua?

            Kyu? Kyu nums[0] = 2 se hum already index 2 tak pohoch rhe the na. Bolo?

            to abhi nums[1] = 3, se hum index 2 par kyu jae, instead hum 3, 4 index par jae.

            Abhi ye hum karege with the help of leftRange and rightRange. 

            And ek or variable lagega farthest.

            to Aao dekhe, ek while loop laga dege jab rightRange < nums.length-1 hai.

            nums[0] = 2, leftRange = 0, rightRange = 0 (inside for loop) humne dekha farthest 
            = max(farthest, i+nums[i]). Farthest basically ye bata ra hai ki current index se kitna
            dur ja skte hai, taki bad me same index se hum kisi dusre index se na pohoche.

            Iske loop ke bad leftRange update kar do rightRange+1 se.
            And rightRange update kar do farthest se.
            and ek variable hoga usko jump++ karte jao.

            jese nums[0] = 2 se hum index 2 par pohoch rhe the and same nums[1] = 3 se bhi pohoch rhe the

            to abhi next dekhte hai:

            nums[1] = 3. leftRange thi 1 and rightRange thi 2. abhi for loop chalega from 1 to and 
            equal to 2.
            farthest humko milega 1+nums[1] se that will be 4.

            and left ho gaya abhi 2(rightRange+1) and rightRange = farthest(4). jump again ++.

            Abhi rightRange == nums.length-1 to while loop break: and return jump.

            Khatam ye solution o(n) me solve ho jata hai.

Neeche dono solution diye hai
*/

// recursive DP

class Solution {
    public int jump(int[] nums) {
        int dp[][] = new int[nums.length][nums.length];

        for(int arr[] : dp){
            Arrays.fill(arr, -1);
        }
        return solve(nums, 0, 0, dp);
    }


    public int solve(int nums[], int i , int jump, int dp[][]){
        if(i >= nums.length-1) return jump;
        
        if(dp[i][jump] != -1) return dp[i][jump];

        int min = Integer.MAX_VALUE;

        for(int j = 1; j <= nums[i]; j++){
            min = Math.min(min, solve(nums, i+j, jump+1, dp));
        }

        return dp[i][jump] = min;
    }
}

// greedy O(n)

class Solution {
    public int jump(int[] nums) {
        int leftRange = 0;

        int rightRange = 0;

        int jump = 0;
        while(rightRange < nums.length - 1){
            int farthest = 0;

            for(int i = leftRange; i <= rightRange; i++){
                farthest = Math.max(farthest, i+nums[i]);
            }

            leftRange = rightRange+1;
            rightRange = farthest;

            jump++;
        }

        return jump;
    }
}
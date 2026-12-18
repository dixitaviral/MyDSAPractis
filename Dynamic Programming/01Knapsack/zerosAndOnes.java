/*
You are given an array of binary strings strs and two integers m and n.

Return the size of the largest subset of strs such that there are at most m 0's and n 1's in the subset.

A set x is a subset of a set y if all elements of x are also elements of y.



Example 1:

Input: strs = ["10","0001","111001","1","0"], m = 5, n = 3
Output: 4
Explanation: The largest subset with at most 5 0's and 3 1's is {"10", "0001", "1", "0"}, so the answer is 4.
Other valid but smaller subsets include {"0001", "1"} and {"10", "1", "0"}.
{"111001"} is an invalid subset because it contains 4 1's, greater than the maximum of 3.
Example 2:

Input: strs = ["10","0","1"], m = 1, n = 1
Output: 2
Explanation: The largest subset is {"0", "1"}, so the answer is 2.

Intution:

1. Bhai simple ques hai aao dekhe intution.
2. Isme simple tumko take and notTake solution likhna hai.
3. But usse pehle per string 0 and 1s count karo and agar vo zero and ones m and n
    se km ya equal ho to take call karo and us take call me m me se zero kam kar do and
    n me se 1. Kyuki current string me tumne utne zeros and 1's already consume kar diye hai.
4. Abhi iske bad not take call likh do as it is just i badhao aage.
5. Last me dono ka max return kar do. Isme tmko 3d dp banani pdegi or koi tareeka ni hai
    . Iterative me space complexity hi kam hogi TC l*m*n hi rhegi jisme l length of array hai.

*/

class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        int dp[][][] = new int[strs.length+1][m+1][n+1];

        for(int arr[][] : dp){
            for(int array[] : arr){
                Arrays.fill(array, -1);
            }
        }
        return solve(strs, m, n, 0, dp);
    }

    public int solve(String strs[], int m, int n, int i, int dp[][][]){
        if(i == strs.length) return 0;

        if(dp[i][m][n] != -1) return dp[i][m][n];
        int arr[] = calculate(strs[i]);

        int zeros = arr[0];
        int ones = arr[1];

        int take = 0;
        int notTake = 0;

        if(zeros <= m && ones <= n){
            take = 1 + solve(strs, m-zeros, n-ones, i+1, dp);
        }

        notTake = solve(strs, m, n, i+1, dp);

        return dp[i][m][n] = Math.max(take, notTake);

    }

    public int[] calculate(String str){
        int arr[] = new int[2];

        int one = 0;
        int zero = 0;
        for(char c : str.toCharArray()){
            if(c == '0') zero++;
            else one++;
        }

        arr[0] = zero;
        arr[1] = one;

        return arr;
    }
}
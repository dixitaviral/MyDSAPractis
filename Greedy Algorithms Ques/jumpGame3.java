/*
Given an array of non-negative integers arr, you are initially positioned at start index of the array. When you are at index i, you can jump to i + arr[i] or i - arr[i], check if you can reach any index with value 0.

Notice that you can not jump outside of the array at any time.

 

Example 1:

Input: arr = [4,2,3,0,3,1,2], start = 5
Output: true
Explanation: 
All possible ways to reach at index 3 with value 0 are: 
index 5 -> index 4 -> index 1 -> index 3 
index 5 -> index 6 -> index 4 -> index 1 -> index 3 
Example 2:

Input: arr = [4,2,3,0,3,1,2], start = 0
Output: true 
Explanation: 
One possible way to reach at index 3 with value 0 is: 
index 0 -> index 4 -> index 1 -> index 3
Example 3:

Input: arr = [3,0,2,1,2], start = 2
Output: false
Explanation: There is no way to reach at index 1 with value 0.

Intution:

1. Bhai ye ques jump game 1 and 2 dono se easy hai.
2. Simple recursion + visited array se hoga ye.
3. Tmhre pas 2 condition hai ya to i+arr[i] par jao ya to i-arr[i].
4. Bas ek condition hai jo index visited kar chuke ho usko vapas visit mat karo for avoiding
    infinite loop.
5. Bas baki deep me isliye ni bata ra kyuki ye bohot easy ques hai.
*/

class Solution {
    public boolean canReach(int[] arr, int start) {
        if(arr[start] == 0) return true;
        return solve(arr, start, new int[arr.length]);

    }

    public boolean solve(int nums[], int i, int visited[]){
        if(i >= nums.length || i < 0) return false;
        
        if(nums[i] == 0) return true;

        if(visited[i] == 1) return false;
 
        visited[i] = 1;

        return solve(nums, i+nums[i], visited) || solve(nums, i-nums[i], visited);
    }
}
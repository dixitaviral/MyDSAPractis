/*
Given an array of intervals intervals where intervals[i] = [starti, endi], return the minimum number of intervals you need to remove to make the rest of the intervals non-overlapping.

Note that intervals which only touch at a point are non-overlapping. For example, [1, 2] and [2, 3] are non-overlapping.

 

Example 1:

Input: intervals = [[1,2],[2,3],[3,4],[1,3]]
Output: 1
Explanation: [1,3] can be removed and the rest of the intervals are non-overlapping.
Example 2:

Input: intervals = [[1,2],[1,2],[1,2]]
Output: 2
Explanation: You need to remove two [1,2] to make the rest of the intervals non-overlapping.
Example 3:

Input: intervals = [[1,2],[2,3]]
Output: 0
Explanation: You don't need to remove any of the intervals since they're already non-overlapping.

Intution:

1. Bhai easy ques hai tumko vo intervals count krte hai jo overlapping hai.
2. Karna isko kese hai aao intution dekhe:
    a. Sabse pehle bhai intervals ko sort kar do on the basis on endtime kyuki overlapping intervals
        sorted hoge to easy rahega overlapping count krna easy hoga. Kyuki ek ke bad ek aa jaege.
    b. Abhi scene ye hai jab sort ho jae to check karo ki prev end time agar chota hai ya equal hai
        to overlapping ni hai and agar bada hai to that means overlapping hai.
    c. to if me check karo overlapping ni hai to aagr badho and overlapping hai else me count++
    d. Akhir me return kar do.
*/

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int count = 0;

        Arrays.sort(intervals, (a,b) -> a[1]-b[1]);

        int start = intervals[0][0];
        int end = intervals[0][1];

        for(int i = 1; i < intervals.length; i++){
            int curStart = intervals[i][0];
            int curEnd = intervals[i][1];

            if(end <= curStart){
                start = curStart;
                end = curEnd;
            }else{
                count++; 
            }
        }

        return count;
    }
}
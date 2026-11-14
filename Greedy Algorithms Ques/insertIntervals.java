/*
You are given an array of non-overlapping intervals intervals where intervals[i] = [starti, endi] represent the start and the end of the ith interval and intervals is sorted in ascending order by starti. You are also given an interval newInterval = [start, end] that represents the start and end of another interval.

Two intervals are considered overlapping if they share at least one point.

Insert newInterval into intervals such that intervals is still sorted in ascending order by starti and intervals still does not have any overlapping intervals (merge overlapping intervals if necessary).

Return intervals after the insertion.

Note that you don't need to modify intervals in-place. You can make a new array and return it.

 

Example 1:

Input: intervals = [[1,3],[6,9]], newInterval = [2,5]
Output: [[1,5],[6,9]]
Example 2:

Input: intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
Output: [[1,2],[3,10],[12,16]]
Explanation: Because the new interval [4,8] overlaps with [3,5],[6,7],[8,10].


Intution:
1. Bhai ye ques hai to straight forward but it take out the soul.
2. Tumko bhai ek interval diya gaya hai usko tumko adjust karna hai between given intervals array.
3. Abhi iski proper conditions mai ni batauga, kyuki vo bohot hectic ho jaegi.
4. Bas 3 steps hai isko solvek krne ke, aao dekhte hai:
    a. To bhai iss problem me tumko 3 steps chahiye bina 3 steps ke ni hogi ye.
    b. 3 steps me hi kyu hogi, dekho bhai tmhre pas:
        i. Kuch aise intervals hoge jo given intervals se pehle aa rahe hoge, to sabse pehle
            to ans array me vo intervals add kar dene hai, and sath hi sath check krna hai
            ki agar koi aisa interval aaya jiska end time, new Interval ke start time se bada hai,
            jiska mtlb hua ki current interval and new interval overlap ho rahe hai, to vahi par
            break kar do.
        ii. Then bhai tmhra dusra loop chalao and isme check karo ki kon kon se intervals overlapping hai
            abhi ye while loop me hum check karege ki kitne intervals overlapping hai and un 
            overlapping ko merge krne ke bad jo naya interval banega usko sirf array me add karna hai.
            After this loop.
            Tip: cross check karo if you need to find overlapping intervals newStart >= cur end
                and newEnd <= cur start ye overlapping conditon hai. Bas cross check yaad rakho and
                hamesha newStart and newEnd comparison me left side me rakhna easy rahga.
        iii. Ab last me jitne bache hue intervals hai unko as it is add kar do.
        iv. Agar tumne ek 2d array banaya hai for returning ans to bhai lag jaege instead banao 
            List<int[]> and last me isko convert krne ka tareeka hai list.toArray(new int[0][]);

Khatam hai ques bhai.
*/

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int newStart = newInterval[0];
        int newEnd = newInterval[1];

        List<int[]> list = new ArrayList();

        int i = 0;

        // bhai is case me vo sare intervals add
        // kar do jo new interval se pehle aa re hai
        // jo ki non overlapping hi hoge.
        while (i < intervals.length) {
            int arr[] = intervals[i];

            // agar current pehle aaega new interval se
            // vo that means current ka end < newStart
            // hence current will be added before newInterval
            if (arr[1] < newStart) {
                list.add(arr);
                i++;
            } else {
                break;
            }

        }
        
        // overlapping intervals take care
        while (i < intervals.length) {
            int arr[] = intervals[i]; //arr = {6,9}

            if (newStart <= arr[1] && newEnd >= arr[0]) { // 1 < 9 || 5
                newStart = Math.min(arr[0], newStart); // 1,2 -> 1
                newEnd = Math.max(arr[1], newEnd); // 3, 5 -> 5
                i++;
            } else {
                break;
            }
        }

        list.add(new int[] { newStart, newEnd });

        // left intervals adding to array
        while (i < intervals.length) {
            list.add(intervals[i]);
            i++;
        }

        return list.toArray(new int[0][]);
    }
}
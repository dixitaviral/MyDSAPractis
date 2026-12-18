/*
You are given an array of integers nums and an integer limit.

Return the size of the longest non-empty subarray such that the absolute difference between every pair of elements in this subarray is less than or equal to limit.

 

Example 1:

Input: nums = [8,2,4,7], limit = 4

Output: 2

Explanation:

Checking every subarray, where the absolute difference is taken over all pairs of its elements:
[8] with maximum absolute diff |8-8| = 0 <= 4.
[8,2] with maximum absolute diff |8-2| = 6 > 4.
[8,2,4] with maximum absolute diff |8-2| = 6 > 4.
[8,2,4,7] with maximum absolute diff |8-2| = 6 > 4.
[2] with maximum absolute diff |2-2| = 0 <= 4.
[2,4] with maximum absolute diff |4-2| = 2 <= 4.
[2,4,7] with maximum absolute diff |7-2| = 5 > 4. Note that the pair (2, 7) is not adjacent, but it is still compared.
[4] with maximum absolute diff |4-4| = 0 <= 4.
[4,7] with maximum absolute diff |7-4| = 3 <= 4.
[7] with maximum absolute diff |7-7| = 0 <= 4.
Therefore, the size of the longest subarray is 2.

Example 2:

Input: nums = [10,1,2,4,7,2], limit = 5

Output: 4

Explanation:

The subarray [2,4,7,2] is valid because every pair of its elements differs by at most 5, the largest being |7-2| = 5.

It cannot be extended to the left, since [1,2,4,7,2] contains the pair (1, 7) with |7-1| = 6 > 5. Therefore, the size of the longest subarray is 4.

Example 3:

Input: nums = [4,2,2,2,4,4,2,2], limit = 0

Output: 3

Explanation:

Since limit = 0, every pair of elements in the subarray must be equal, so only runs of identical values qualify.

The longest such run is [2,2,2], of size 3.

Intution:

1. Bhai ye ques bhi dekhne me easy hai and krne me bhi easy hi hai bas tum concept pakad lo to.
2. Ques keh raha hai ki har subarray ke har pair ka abs diff nikalo and agar vo limit se kam ya equal hua 
    to aise check krte krte longest subarray length return karo.
3. Abhi tum kahoge simple hai sliding  window se ho jaega ha ho jaega but iski ek trick hai ni hai to tum
    vapas se o(n) lagagoge for finding diff b/w every possible pair of a subarray and then if it's 
    lesser than limit or equal store window size.
4. Else shrink the winow.
5. Tareeka ye hai minheap and maxheap maintain karo with index of every entry.
6. Abhi jab tak minheap peek and max heap peak ka abs diff less than or equal to limit record window size
7. Else shrink the window until peeks diff is greater than limit. 
8. Firs do i++, as you need to shrink the window and then 
9. Inside this two more while loop which will check out index of heap elemenets if index is < i then remove it.
10. At Last return max window.
*/

class Solution {
    public int longestSubarray(int[] nums, int limit) {
        int i = 0;
        int j = 0;

        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b) -> a[0]-b[0]);
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b) -> b[0]-a[0]);

        int maxlen = 0;
        int diff = 0;

        while(j < nums.length){
            minHeap.add(new int[]{nums[j], j});
            maxHeap.add(new int[]{nums[j], j});

            diff = maxHeap.peek()[0] - minHeap.peek()[0];

            if(diff <= limit){
                maxlen = Math.max(maxlen, j-i+1);
                j++;
            }else{
                while(maxHeap.peek()[0] - minHeap.peek()[0] > limit){
                    i++;

                    while(!minHeap.isEmpty() && minHeap.peek()[1] < i){
                        minHeap.poll();
                    }

                    while(!maxHeap.isEmpty() && maxHeap.peek()[1] < i){
                        maxHeap.poll();
                    }
                }
            }
        }

        return maxlen;
    }
}

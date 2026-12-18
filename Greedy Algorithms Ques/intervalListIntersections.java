/*
You are given two lists of closed intervals, firstList and secondList, where firstList[i] = [starti, endi] and secondList[j] = [startj, endj]. Each list of intervals is pairwise disjoint and in sorted order.

Return the intersection of these two interval lists.

A closed interval [a, b] (with a <= b) denotes the set of real numbers x with a <= x <= b.

The intersection of two closed intervals is a set of real numbers that are either empty or represented as a closed interval. For example, the intersection of [1, 3] and [2, 4] is [2, 3].

 

Example 1:


Input: firstList = [[0,2],[5,10],[13,23],[24,25]], secondList = [[1,5],[8,12],[15,24],[25,26]]
Output: [[1,2],[5,5],[8,10],[15,23],[24,24],[25,25]]
Example 2:

Input: firstList = [[1,3],[5,9]], secondList = []
Output: []

Intution:

1. Bhai ye ques hai easy dekhne me hi tough lgta hai.
2. Aao pehle ques smjhe ki bhai kya keh raha hai. Sabse pehle 0,2 and 1,5 ka intersaction dekhte hai
    kya hoga.
3. So dekho konse number hai jo 0,2 and 1,5 me common hai that is 1,2 to ye intersection hai. 
4. Abhi isko nikaloge kese simple hai dono intervals ke start ka max and dono intervals ke
    end ka min nikalo jo niklege do pints whi instersection hai.
5. Abhi kisi kise me galat intervals bhi nikal jate hai to valid check kar lo ki agar
    start <= end then only ans me store karo.
6. Abhi last me tumko ye check karna hai kiska end chota hai usi pointer ko aage badha do kyuki jiska pointer bada 
    hoga next interval usse bade hi milege and humko current vale bade interval se chote vale interval ke aage or intersections
    mil skte hai.
Bas last me ans return kar do.
*/

class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        int i = 0;
        int j = 0;

        List<int[]> ans = new ArrayList();

        while(i < firstList.length && j < secondList.length){
            int first = Math.max(firstList[i][0], secondList[j][0]);
            int second = Math.min(firstList[i][1], secondList[j][1]);

            if(first <= second)
                ans.add(new int[]{first, second});

            if(firstList[i][1] < secondList[j][1]){
                i++;
            }else{
                j++;
            }
        }

        return ans.toArray(new int[0][]);
    }
}
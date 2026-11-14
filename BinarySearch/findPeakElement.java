/*
A peak element is an element that is strictly greater than its neighbors.

Given a 0-indexed integer array nums, find a peak element, and return its index. If the array contains multiple peaks, return the index to any of the peaks.

You may imagine that nums[-1] = nums[n] = -∞. In other words, an element is always considered to be strictly greater than a neighbor that is outside the array.

You must write an algorithm that runs in O(log n) time.

 

Example 1:

Input: nums = [1,2,3,1]
Output: 2
Explanation: 3 is a peak element and your function should return the index number 2.
Example 2:

Input: nums = [1,2,1,3,5,6,4]
Output: 5
Explanation: Your function can return either index number 1 where the peak element is 2, or index number 5 where the peak element is 6.

Intution:

1. Bhai ye ques easy hai agar tumne trick pakad li to easy hai ques.
2. Ques keh ra hai koi peak element mile return karo index uska.
3. Abhi iski intution dekhte hai:
    a. Dekh bhai intution simple hai tumko bas ye pata lagana hai ki peak element kidhar hoga.
    b. Aisa ni hai ek hi peak elememt milega bohot sare ho skte hai but tumko koi ek batana hai.
    c. To agar isme apan binary search lagagege to kese karege aao dekhe.
    d. Sabse pehle to ye smjho ki agar array me sirf ek number hai to uske left and right me koi
        or element ni hai that means vahi peak element hai. To condition iski likh do sbse pehle.
    e. Abhi dusra ye ki 0th element ya n-1 element peak ho skta hai agar 0th element se right vala
        number chota hai 0th element se. To Return 0 index.
    f. Abhi n-1 vala element peak ho skta hai agar n-2 vala element n-1 vale se chota ho to, in this
        case return n-1;
    g. Ab 0 and n-1 vala case to humne sort kar diya pehle hi to hamare pas range bachi hai low = 1
        and high = n-2. Agree?
    h. Abhi tumko binary search lagani hai is range me abhi tum kahoge theek hai but lagae kya. AAo
        batau.
    i. logic simple hai dekho bhai mid nikalo abhi mid peak element hone ke kya possibility hai, agar
        mid-1 and mid+1 se bada hua mid to mid peak hai return mid then.
    j. Abhi agar mid peak ni hai to mid-1 check karo, agar mid-1 < mid that means peak left me ni hoga
    . Agar ni smjhe to batao man lo ye array diya hai 1 2 3 4 5 4 3 2 1. Isme peak 5 hai smjh aa ra hai
    na? Badhiya abhi man lo mid 4 par hua to peak kidhar hoga 4 se left ya right. Kyuki agar tum left
    dekhoge to 4 se chhote element hai mtlb increasing sequence me peak ni milega na bhai. To right
    me dekho.

    k. Abhi agar mid+1 bada hai mid se that means increasing sequence continue hai to left me milega
        peak.
    l. Bas to aise left right shrink karo and mid par peak mil jaega tumko.

Khatam.
*/

class Solution {
    public int findPeakElement(int[] nums) {
        int low = 1;
        int high = nums.length-2;

        if(nums.length == 1){
            return 0;
        }

        if(nums[0] > nums[1]){
            return 0;
        }

        if(nums[nums.length-1] > nums[high]){
            return nums.length-1;
        }

        while(low <= high){
            int mid = (low+high)/2;

            if(nums[mid] > nums[mid-1] && nums[mid] > nums[mid+1]){
                return  mid;
            }               
            else if(nums[mid-1] < nums[mid]){
                low = mid+1;
            }else{
                high = mid-1;
            }                                                                                                        
        }

        return -1;
    }
}
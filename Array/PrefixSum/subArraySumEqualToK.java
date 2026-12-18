/*
Given an array of integers nums and an integer k, return the total number of subarrays whose sum equals to k.

A subarray is a contiguous non-empty sequence of elements within an array.

 

Example 1:

Input: nums = [1,1,1], k = 2
Output: 2
Example 2:

Input: nums = [1,2,3], k = 3
Output: 2
 

Intution:
1. Bhai ye ques hai prefix sum pattern ka.
2. Ques smjhane ki zrurt hai ni straight forward hai.
3. Baat krte hai intution ki:
    a. Sbse pehle logic smjhte hai:
        i. Karna ye hai ki index 0 se start karo and ek sare elements ko har loop cylce me add krte raho.
        ii. Sath hi sath 3 har cycle me vo sum ko ek map me store krte jao, with that curSum frequency.
        iii. Abhi 2 second step me map me store krne se pehle ye check kar lo, ki jo curSum-k hai, 
            aisi koi entry map me hai, if yes, then vo entry kitni bar aai, usko count me add kar do.
        iv. Yhi hua prefix sum pattern.
        v. Ek important step, map ko initialize krne ke bad ek default entry krna zaruri hai,
            jo ki hai map.put(0,1).
        vi. Ye isliye ki man lo k and curSum equal ho gye, to unka diff 0 aaega, which means ki ek
            valid subarray mil gaya hai, to uska count bhi add krna hai.
    b. Abhi upr jo logic hai usi ko neeche implement kiya hai. That's it


    tumne asal me notes si se ni banae pehle and that's the reason ki mujhe ekdm ni smjh aaya.

    Yaha logic ye lag raha hai ki jo um ye line likh rahe ho na curSum - k isko man lo result aaya

    x, to ye x kya hai. x is nothing but a subarray value.

    curSum - k se jo value nikal kar aa ri hai vo agar map me present hai ya jitni bar present hai

    utni bar ek subarray count hoga jiski value k hai.

    example se smjhata hu

    man lo array hai
                    0 1 2  3 4 5
    array =        [1,2,1,-1,2,1]
    prefSum =      [1,3,4, 3,5,6]
    k = 3
    agree ho prefix sum se

    Abhi mujhe batao subarray 4->5 ke beech ne kitne 3 sum ke subarray hoge, main array ki dekh kar bata do
    to 4 par hai 2 and 5 par hai 1 hua 3. To mtlb 4 se 5 tak 1, 3 sum ka subarray hai. Theek agree?

    Ab mai tumse aise puchu ki bhai mere index 5 tak kitne aise subarray hai jinka sum 3 hai.

    to index 5 par hamara sum hai 6. Agar hum six ko previous jitne subarray sum hai like 5,3,4... dekho prefix sum vale array me
    aise hi hai na.

    Agar hum 6 - 5 kare to kya aaega 1 correct. Abhi 6-5 krke hum kya bol rahe hai. Ki bhai mujhe 1 size ke subarray ka sum batao

    to 5 index par hai. to jab tumne 6-5 kiya tab kya aaya 1. And main array me dekho 5 index par kya hai 1.

    Upar jo bataya dhyan rakhna theek.

    Abhi dekho similarly agar hum 6-3(prefixSum at index 3) kare to aaya 3. Isko mtlb kya hua, iska mtlb hua ki

    hum keh re hai ki agar hum subarray sum(0,5) ko agar subarraySum(0,3) se minus kar de. To hamare pas subarray sum
    bachega 3 and ye subarray sum hoga subarray(4,5) ka. Pehle ye batao isse agree kar rahe ho ya ni?

    Agar agree kar rahe ho to ek cheez or karo. Ki agar tum subarray sum (0,1) ko subarray sum (0,5) se minus kar do.
    To tumko subarray sum milega of range (2,5) milega na?

    Agree. Badhiya. Abhi dekho upar ke do points subarray sum (0,3) amd subarraySum(0,1) kya hai 3 hi hai na?

    Badhiya, abhi agar tum iss ye freq count kar lo, ki 3 jo hai 2 bar aa ra hai. Jiska mtlb ye hua ki bhai
    current subarray sum - k agar 3 hua and 3 jitni bar present hai array me utne hi subarray ho jaege.

    Jab tumne prefix sum 6 se k min kiya to tum k sum peeche gye means 3 points peeche gye. 3 points peeche jakr tum kaha pohoche
    3 subarray sum par index 3 abhi yaha se dekho 3-1+1 = 3 to vapas kaha pohoche subarray sum 3 par jo ki hai index 1 par.

    Iska mtlb hum agar sare prefix sum ki frequency count krte hue chale and current prefix sum se k minus kar de jo vo value aaegi agar vo hai
    mao me that means hum k point peeche jaa skte hai and jitni frequency me present hai utne hi subarray hoge jinka sum 3 hoga.
*/

class Solution {
    public int subarraySum(int[] nums, int k) {
        int curSum = 0;
        int count = 0;

        Map<Integer, Integer> map = new HashMap();
        
        map.put(0, 1);

        for(int num : nums){
            curSum += num;
            
            if(map.containsKey(curSum - k)){
                count += map.get(curSum - k);
            }

            map.put(curSum, map.getOrDefault(curSum, 0)+1);

        } 

        return count;
    }
}
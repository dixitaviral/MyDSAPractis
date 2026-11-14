/*
You are given an integer array nums. You are initially positioned at the array's first index, and each element in the array represents your maximum jump length at that position.

Return true if you can reach the last index, or false otherwise.

 

Example 1:

Input: nums = [2,3,1,1,4]
Output: true
Explanation: Jump 1 step from index 0 to 1, then 3 steps to the last index.
Example 2:

Input: nums = [3,2,1,0,4]
Output: false
Explanation: You will always arrive at index 3 no matter what. Its maximum jump length is 0, which makes it impossible to reach the last index.

Intution:

1. Bhai ye question dekhne me easy hai but tricky hai solution bohot chota hai but tricky hai.
2. Pehle ques dekhte hai kya keh raha hai. Ques keh raha hai ki bhai tumko ek array diya hai
    ab is array me jo values hai un value ke equal array me utna lambda jump
    laga skte ho tum. And ye krte krte ye batao ki array ke end tak ja paoge ya ni.
3. Ab iska intution dekhte hai:
    a. Sabse pehle to yrr dp and recursion se hoga ye ki current par khade hokr dekho next tum 
        kitna aage ja skte ho and sare combinations check karo. Jo ki complexity jaegi 2^n.
    b. Bas ek cheez common hai that is tumko index ke form me khelna hoga numbers ke chakkar me pade
        to dikkat ho jaegi.
    c. Ab aati hai optimal approach:
        1. Simple hai bhai idea ye hai ki hum lalchi kaam karege bole to greedy one.
        2. Abhi isme hai kya ki humko end tak pohochne se mtlb hai chahe jese bhi pohoche, extra jumps ke sath
            pohochte kya fark padta hai.
        3. To bhai jo bhi maximum jump mile aage chalte hue usko consider krte jao.
        4. Man lo pehle par kahde ho tum abhi max jump pehli hogi. Agree?
        5. Badhiya ab socho cur jump jo hai usse tum ek ek krke aage jump karoge na
            means 0th jump se agar do jump mari to pohoche 2nd index par right. To jumps consecutive hai
            agree?
        6. Ab smjho current jump tumne max jump man li and then loop aage chala just next vali jump current se 
            zada hai to maxJump hua update to curr one? Agree?
        7. Ab thora deep jate hai ek edge case discuss krne accha ye batao curr jump se min curr index se next 
            index jane ke liye min kitni jump value chahiye at that index? min 1 right. Agar 0 hui to, to jump ho 
            paegi ni.
        8. To ye ek edge case mila na ki bhai agar tum aage badh gye and tmhri prev maxJump hai current index
            se kam hai. To laude ki tum current tak pohoche kese, to bhaag sale return false.
        9. Ek or example ki bhai mere jab prev par jump 0 thi to tum 1 index par kese aa gye. Correct hai na to ye check
            humko false cases smbhalne me help karta hai.
        10. Abhi maxJump kese nikaloge ki kaha tak tum jump kar skte ho. Man lo i = 1 and and jump[i] = 3 hai, to socho
            current index se kitna aage max jump kar skte ho i+jump[i] right mane 1+3 = 4.
        11. Badhiya abhi agar ye maxJump nums.length-1 ke barabar ya usse badi hai to msst return true.
        12. loop end par return false.
    Khatam.
*/

// recursion solution
class Solution {
    public boolean canJump(int[] nums) {
        return solve(nums, 0);
    }

    public boolean solve(int[] nums, int i) {

        if(i >= nums.length - 1) {
            return true;
        }

        for(int j = 1; j <= nums[i]; j++) {

            if(solve(nums, i + j)) {
                return true;
            }
        }

        return false;
    }
}

// optimal greedy solution
class Solution {
    public boolean canJump(int[] nums) {
        int maxReach = 0;

        for(int i = 0; i < nums.length; i++){
            
            /* Dekho bhai maxReach ka mtlb hai ki tum current se
            kitna aage ja skte ho. Agree?
            Abhi agar current index i bada hoga maxReach se uska mtlb
            ye nikal raha hai ki prev index jisse maxReach decide hua hai
            uski jump value current index se choti hai,
            jiska mtlb ye hua ki bhai jab tum prev index jisse maxReach ki value
            nikli hai usse jump krke current index tak aa hi ni skte 
            to bhai iske aage bhi ni ja skte, abhi tum ye soch skte ho
            ki beech me ye condition aa gyi to, mai kahuga agar aai to
            false return karo bindas kyuki hum maxReac maintain kar rahe 
            hai. */
            if(i > maxReach) return false;

            // maxReach maintain krne ka mtlb ye hai ki ki bhai
            // tum kitna aage tak ja skte ho. And agar beech me tumko
            // maxReach se zada koi jump mil jati hai jo tumko
            // current maxReach se jada reach dega to update it.
            maxReach = Math.max(maxReach, i+nums[i]);

            if(maxReach >= nums.length-1) return true;
        }


        return false;
       
    }
}
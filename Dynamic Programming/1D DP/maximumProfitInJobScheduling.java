/*
We have n jobs, where every job is scheduled to be done from startTime[i] to endTime[i], obtaining a profit of profit[i].

You're given the startTime, endTime and profit arrays, return the maximum profit you can take such that there are no two jobs in the subset with overlapping time range.

If you choose a job that ends at time X you will be able to start another job that starts at time X.



Example 1:



Input: startTime = [1,2,3,3], endTime = [3,4,5,6], profit = [50,10,40,70]
Output: 120
Explanation: The subset chosen is the first and fourth job.
Time range [1-3]+[3-6] , we get profit of 120 = 50 + 70.
Example 2:



Input: startTime = [1,2,3,4,6], endTime = [3,5,10,6,9], profit = [20,20,100,70,60]
Output: 150
Explanation: The subset chosen is the first, fourth and fifth job.
Profit obtained 150 = 20 + 70 + 60.
Example 3:



Input: startTime = [1,1,1], endTime = [2,3,4], profit = [5,6,4]
Output: 6

Intution:

1. Bhai ques dekhne me hard hai but hai ni hard utna. Aao dekhe intuition:
    a. To isko solve krne ke do tareeke hai ek tareeka hai pure re DP but usme MLE aati hai but aao still dekhte hai
        so that second way me intution building me help hogi.
    b. To bhai merge intervals ke jese hi isme bhi check karna hai ki konsi job hai jiska start time current
        endTime se bada ya equal hai.
    c. Also iss ques me max profit nikalna hai and it doesn't matter ki sari jobs complete krte ho ya ni. Means
        hamare pas me choices hai ki current job lu ya na lu.
    d. Bas choices me DP lag jata hai. But bro ek simplification bhi kar lena, simplification ye karna hai tumko
        3 array diye hai unko ek bana do. List of List of Integers and nested list me 0, 1, 2 index par start time
           end time and profit store kar do.
    e. Abhi job scheduling ki baat hai to jobs ko start time ke basis par sort kar skte hai to kar do.
    f. Abhi sort krne ke bad recursion call kar do. But isme vahi scene hai ki jo 0th index vali job hai usme bhi
        choices leni hai.
    g. To uske liye humko pata hai kese krte hai, index ko -1 send karo and profit bhi maintain krna hai to
        profit ko 0 send kar do.
    h. Abhi take and not take vale cases banege. Jisme take tabhi karna hai jab prevEnd time current startTime
        se less ya equal ho. Also pehla index -1 hoga to outofbound error dega to uske -1 check laga do.
    i. Abhi not take vala case har bar chalega kyuki tumko current skip bhi karna hai.
    j. Abhi base case tmhra list jo banai hai vo outofbound ho jaegi to vo banega.
    k. Base case ke alava max of take and nottake return hoga and dp states banegi end time job index and current index.
    l. Mene pehle endTime khud state banai thi jiske liye dp bohot badi banani pdti, isliye prevend time recursion me
        as index pass karege.
    m. fir ye scene aata hai ki prev end time fetch krna hoga, but first time endtime index -1 hoga to condition laga dena
        ki -1 na ho tabhi fetch kare.
    n. Bas khatam hai. But ye still MLE dega kyuki dp constraints ke hissab se bohot badi banegi.
    o. To aao next approach dekhte hai kya hai. Iski TC hogi tmhri n^2.
2. Next Approach more optimal isme hum use karege binary search.
    a. Ab tum kahoge yrr binary search kaha lagae de rahe ho.
    b. Bhai lagegi binary search, dekho baki sara solution same rahega sirf ek jagah binary search lagane se kaam
        ban jaega.
    c. Abhi dekho jab take case aata hai tab tum i+1 krke next job check krte ho theek. Abhi next job ka start time
        current end se chota hua to aage jaoge hi ni.
    d. To fir socho dono take and notTake linear check kar rahe hai. And humko pata hai list jo humne banayi hai vo sorted
        hai. And take ke case me profit consider kar rahe hai, to agar humko next valid job pata chal jae to
        linear search ni krni pdegi plus hamari ek state bhi kam ho jaegi.
    e. Aao dekhe kese. Jaha hum take call kar rahe hai, usse pehle hum binary search kare on the list to search
        which will be the valid next job. Start me i = 0 hoga to humne current job consider kari and i+1 as low se lekr
        list.size()-1 as high take search kiya ki jo 0th job ka endTime hai, vo kis job ke starttime se just chota hai.
    f. To binary search to ab laga loge yrr vo ni batauga, jab humko greater startTime vali job mile tab high = mid-1 kar
        do, taki or koi prev jobs me se asnwer ho to vo ban jae.
    g. Bas abhi jab binary search ruke to low return kar do. Yahi low apni next valid job hogi.
    h. Bas isi next ko pass kar do next recursion call me, abhi since valid index tumko khud binary search nikal kar de
        ra hai to tumko prevEndTime track krne ki bhi zrurt ni hai. To usko bhi hata do
    i. And jo notTake call hai vo as it is i+1 par chalegi.
    j. and conditions hat jaegi job time check vali kyuki vo binary search se already ho ra hai.
    k. seedha seedha ho jaega, iski complexity ho jaegi n log n.

Khatam
*/

// dp solution MLE one

class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = profit.length;

        int dp[][] = new int[n+2][n+2];

        for(int arr[] : dp){
            Arrays.fill(arr, -1);
        }

        List<List<Integer>> list = new ArrayList();

        for(int i = 0; i < n; i++){
            list.add(List.of(startTime[i], endTime[i], profit[i]));
        }

        Collections.sort(list, (a,b) -> Integer.compare(a.get(0), b.get(0)));

        return maxProfit(list, -1, 0, dp);
    }

    public int maxProfit(List<List<Integer>> list, int end, int i, int dp[][]){
        if(i >= list.size()) return 0;

        if(dp[end+1][i] != -1) return dp[end+1][i];

        int curStart = list.get(i).get(0);
        int curProfit = list.get(i).get(2);

        int take = 0;
        int notTake = 0;

        int prevEnd = 0;

        if(end != -1)
            prevEnd = list.get(end).get(1);

        if(end == -1 || prevEnd <= curStart){
            take = curProfit + maxProfit(list, i, i+1, dp);
        }

        notTake = maxProfit(list, end, i+1, dp);

        return dp[end+1][i] = Math.max(take, notTake);
    }
}


// dp + binary search solution
class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = profit.length;

        int dp[] = new int[n+2];

        Arrays.fill(dp, -1);

        List<List<Integer>> list = new ArrayList();

        for(int i = 0; i < n; i++){
            list.add(List.of(startTime[i], endTime[i], profit[i]));
        }

        Collections.sort(list, (a,b) -> Integer.compare(a.get(0), b.get(0)));

        return maxProfit(list, 0, dp);
    }

    public int maxProfit(List<List<Integer>> list, int i, int dp[]){
        if(i >= list.size()) return 0;

        if(dp[i] != -1) return dp[i];

        int curProfit = list.get(i).get(2);

        int take = 0;
        int notTake = 0;

        int next = searchValidJob(list, i+1, i);

        take = curProfit + maxProfit(list, next, dp);

        notTake = maxProfit(list, i+1, dp);

        return dp[i] = Math.max(take, notTake);
    }

    public int searchValidJob(List<List<Integer>> list, int low, int prevJob){
        int high = list.size()-1;
        int prevEndTime = list.get(prevJob).get(1);

        while(low <= high){
            int mid = (low+high)/2;

            int startTime = list.get(mid).get(0);

            if(prevEndTime <= startTime){
                high = mid-1;
            }else{
                low = mid+1;
            }
        }

        return low;
    }
}




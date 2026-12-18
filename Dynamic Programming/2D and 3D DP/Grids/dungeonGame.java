/*

The demons had captured the princess and imprisoned her in the bottom-right corner of a dungeon. The dungeon consists of m x n rooms laid out in a 2D grid. Our valiant knight was initially positioned in the top-left room and must fight his way through dungeon to rescue the princess.

The knight has an initial health point represented by a positive integer. If at any point his health point drops to 0 or below, he dies immediately.

Some of the rooms are guarded by demons (represented by negative integers), so the knight loses health upon entering these rooms; other rooms are either empty (represented as 0) or contain magic orbs that increase the knight's health (represented by positive integers).

To reach the princess as quickly as possible, the knight decides to move only rightward or downward in each step.

Return the knight's minimum initial health so that he can rescue the princess.

Note that any room can contain threats or power-ups, even the first room the knight enters and the bottom-right room where the princess is imprisoned.



Example 1:


Input: dungeon = [[-2,-3,3],[-5,-10,1],[10,30,-5]]
Output: 7
Explanation: The initial health of the knight must be at least 7 if he follows the optimal path: RIGHT-> RIGHT -> DOWN -> DOWN.
Example 2:

Input: dungeon = [[0]]
Output: 1

1. Bhai dekh ques simple hai, tumko keh ra hai bhai ki bottom right cell me princess fasi hai and tumne ek knight bheja hai
    jo ki top left cell se shuru karega.
2. Agar cell ki value positive hai that means knight ki health utne points increase hogi. Agar cell ki value
    negative hai that means knight ki health utne points decrease hogi, agar 0 hai to kuch ni hoga.
3. Also kisi bhi moment par knight ki health agar 0 ya usse kam hui to bhai knight is dead, to vo avoid karna hai.
4. Abhi isko karne ke do tareeke hai, aao dekhe:
    1. Simple binary search on answers. ques ke constraint dekho and check karo kitne max cell and unki value ho skti hai
        is ques ke hisaab se 40k to mene 100000 ke liya tha.
    2. Abhi left tmhra hamesha 1 hoga kyuki knight hamesha zinda rehna chahiye to min health 1 to rhegi hi and right ho gaya
        tmhra 100000 upar discuss kiya tha jo.
    3. Abhi simple binary search chalao and mid nikalo health ka, agar mid health par bottom right tak pohoch jate hai to means
        that is a ans candidate store it as ans and then right = mid-1, kyuki humko or chota ans chahiye.
    4. else left = mid+1;
    5. Abhi agar mid health ke sath bottom right pohoch raha hai to uske liye method lilkhna pdega na jo ki hoga ek
        recursive solution jisme tum mid health lekr right and down traverse karoge.
    6. Base case hoga agar overflow hota hai to false return and agar hum bottom right me pohoch gye to true.
    7. Then agar health <= 0 to return false.
    8. Abhi ek right call row, col+1 and ek down call row+1, col. And dono ka or return krna hai.
    9. Khatam. Iski time complexity hogi log(right(max matrix value i.e. 40k and humne 100000 li thi) * 2^m*n*mid);
    10. Isko memoise kr skte ho but 3 state hogi row, col, mid(health).

5. Abhi bat krte hai recursion + dp solution ki jo ki thora tricky hai but smjh gye to code easy hai. Aoo dekhe:
    a. Sabse pehle to ye socho ki tumko recursion hit kar gaya hoga ki humko ans vapas aate waqt calculate krna hai
        kyuki agar hum kisi way se bottom right pohoch hi ni pae to ans ni calculate hoga.
    b. To sochne vali baat hai jab return hoga recursion to return kya karega, aao smjhe.
    c. Dekho bhai man lo hum current cell i, j par hai abhi i, j par hum aae hoge either i-1, j se ya fir i, j-1 se
    d. Agar current cell i, j ki value -n hai, that means knight agar i,j cell par aaya to uski health kam ho jaegi, to current cell
        i,j prev cells ko return karna chahiye ki bhai mere pas aana to n(positive)+1 health lekr aana.
    e. Isko aise smjho example ki current cell ki value -5 hai, that means knight will loose 5 points from his health if he comes
        to current cell i,j. So from prev cell he should have 5 health correct but with that 5-5 will be 0 and he will be dead.
        To 5+1 health honi chaiye means we will return 6.
    f. Abhi man lo positive value hui i,j ke pas let's say n. To is case me agar knight current cell par aata hai to bhai usko current
        cell par aane ke liye bas jinda rehna hoga, baki current ell par aakr or points badh jaege. To return 1. Agree?
    g. Badhiya, abhi overflow hua to return int max.
    h. Abhi ye sab krne ke bad hamare pas right se and left se do value hogi, and ques humse keh ra hai min health batao. to Hum right and
        left ka min le lege. But Man lo hum bottom left par hai -5 value hai usne 6 return kiya apne prev cells ko jo ki hai i-1, j and
        i, j-1. Abhi in cells ke pas jo value hai vo bhi to affect karegi ans ko. Man lo i, j-1 par hai -10 and i-1, j par hai 1.
    i. To abhi -10 apne prev ko kya return kare and same for 1. Dekho bro return hua 6, -10 value cell ko, abhi iska mtlb ye nikal raha hai
        ki bhai -10 ke prev cell ke pas knight ki health ek to 10 ho taki vo next cell ki -10 ko bear kar ske, for bottom left cell ne
        bola hai ki mujhe 6 chahiye tab princess bachegi, to +6 vo total hua 16 to -10 return karega 16.
    j. Abhi 1 kya return karega ki bhai bottom right me jane ke liye 6 chahiye and mere pas 1 hai to agar prev cell 5 health ke sath aae
        to 1 health mai de duga haina. To iska formula bana min(right, left) - dungeon[row][col] -10 aaya to add ho gaya 6 se. 1 aaya
        to subtract ho gaya bana 5.
    k. Abhi man lo -10 ki jagah 30 hota to iska mtlb hota ki jo 6 health chahiye bottom right tak pohochne ke liye vo already hai mere pas
        to bhai mere prev cell me sirf zinda hokr mere tak aa jao that means 1. To is formulae me rakho to aaega min(right, left) - dungeon[row][col] =
        6-30 = -24.
    l. Abhi isi result ko hum ek variable me store karege and kahegi agar ye value <= 0 hai that means current cell value bohot badi hai to return 1.
        else return that value.
    m. Abhi dp laga do and initialise with -1.

    Khatam. 



*/


// binary search + recursion: complexity -> log(right) * 2^m*n*mid;

class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int right = 100000;
        int left = 1;

        int result = 0;

        while(left <= right){
            int mid = (left+right)/2;

            if(canRescue(mid, 0, 0, dungeon)){
                right = mid-1;
                result = mid;
            }else{
                left = mid+1;
            }
        }

        return result;
        // return rescue(dungeon, dungeon.length-1, dungeon[0].length);
    }

    public boolean canRescue(int health, int row, int col, int dungeon[][]){
        if(row >= dungeon.length || col >= dungeon[0].length) return false;

        int newHealth = health + dungeon[row][col];

        if(newHealth <= 0) return false;

        if(row == dungeon.length-1 && col == dungeon[0].length-1) return true;

        boolean right = canRescue(newHealth, row, col+1, dungeon);

        boolean down = canRescue(newHealth, row+1, col, dungeon);

        return right || down;
    }
}


// recurison + DP solution

class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int dp [][] =  new int[dungeon.length+1][dungeon[0].length+1];

        for(int arr[] : dp){
            Arrays.fill(arr, -1);
        }

        return rescue(dungeon, 0, 0, dp);
    }

    public int rescue(int[][] dungeon, int row, int col, int dp[][]){
        if(row >= dungeon.length || col >= dungeon[0].length) return Integer.MAX_VALUE;

        if(dp[row][col] != -1) return dp[row][col];

        if(row == dungeon.length-1 && col == dungeon[0].length-1) {
            if(dungeon[row][col] < 0){
                return Math.abs(dungeon[row][col])+1;
            }else{
                return 1;
            }
        }

        int right = rescue(dungeon, row, col+1, dp);

        int down = rescue(dungeon, row+1, col, dp);

        int ans = Math.min(right, down) - dungeon[row][col];

        return dp[row][col] = ans < 0 ? 1 : ans;
    }
}
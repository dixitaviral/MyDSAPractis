/*
You are given a 2D integer array intervals where intervals[i] = [lefti, righti] represents the inclusive interval [lefti, righti].

You have to divide the intervals into one or more groups such that each interval is in exactly one group, and no two intervals that are in the same group intersect each other.

Return the minimum number of groups you need to make.

Two intervals intersect if there is at least one common number between them. For example, the intervals [1, 5] and [5, 8] intersect.

 

Example 1:

Input: intervals = [[5,10],[6,8],[1,5],[2,3],[1,10]]
Output: 3
Explanation: We can divide the intervals into the following groups:
- Group 1: [1, 5], [6, 8].
- Group 2: [2, 3], [5, 10].
- Group 3: [1, 10].
It can be proven that it is not possible to divide the intervals into fewer than 3 groups.
Example 2:

Input: intervals = [[1,3],[5,6],[8,10],[11,13]]
Output: 1
Explanation: None of the intervals overlap, so we can put all of them in one group.

Intution:

1. Dekho bhai ye ques bhi tricky hai and lagega bhi thora tricky tarah se.
2. Tumko bas ye batana hai kitne groups banege jo intersecting ni hai vo bhi minimum.
3. Ab iske do tareeke hai:
    a. Ya to do nested loop lagao and har combination check karo ki intersection/overlapping kya
        kitne hai..
    b. Then jitne overlapping hai utne intersection count hoge.
    c. Last me max count kar lo. And return kar do.

    Dursa Tareeka, jo optimal hai:
    1. Sabse pehle ek priority queue bana lo. Ab is ques ko aise smjho ki tmhre pas trains ki
        do hai and tuko batana hai ki kitne min platforms needed hai.
    2. To simple sa logic ye hai ki agar tum sari trains ka arrival time + ek arrival marker
        and sari trains ka departure time with a departure marker ek min heap me add kar do.
    3. Min heap basically sort hogi arrival time se. Also ek condition hai ki agar kinhi do
        intervals ka arrival and depart time same hai and tumne queue me aise store kiya hai
        6,1 (1 for arrival) then 6,2 (2 for departure) abhi is case me agar 6 ke basis par sort
        karege to departure pehle ho skta hai. But humko arrival pehle krna hai is case me.
        To same time agar hai to ordering hogi on basis of marker.
    4. Bas abhi queue se poll kar do and check karo ki arrival hai if yes then count ++ else count--;
    5. Plus max count maintain karo, kyuki max count hi batayega ki kitne min stations chahiye.
    6. Abhi ye isliye kyuki aar tum seedha count return krte ho to coun++ and count-- hota rehta hai
        humko peak count nikalna hai.
Bas khatam
*/

class Solution {
    public int minGroups(int[][] intervals) {
        /*

            Is ques ko train kab aai or kab gyi aise smjh and tujhe batana hai ki train ke
            arrival and depart time ko dekhte hue min kitne platform chahiye.
            is prioroity ueue condition me tum confuse na ho isliye note chor raha hu.
            if(a[0]==b[0]) return b[1]-a[1] kyu?

            Dekho bhai tumne neeche ques me train aai train gyi aise count kar rahe max
            platforms required right, train aai mtlb arr[1] = 1 gyi mtlb arr[1] = 2;

            Abhi man lo do train same time par aai 1,5 and 1,10. Isko tum PQ me
            agar bina upar batai condition ke daloge to aise jaega (1,1) (5,2) 
            (1,1){10,2}. Dekha kya hua dono train 1 baje aai but tune process kiya ki 
            1 baje aai 5 baje gyi and vapas 1 baje aai and 10 baje gyi arre kese. 1 kya
            din me 3-4 bar bajta hai ni na. Tabhi 

            Agar arrival time same hai to usko arrival ya depart flag se sort karo.
        */

        // if(intervals.length == 1) return 1; 
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> {
            if(a[0] == b[0]){
                return a[1]-b[1];
            }

            return a[0]-b[0];
        });

        int count = 0;
        int max = 1;
        for(int i = 0; i < intervals.length; i++){
            pq.add(new int[] {intervals[i][0], 1});
            pq.add(new int[] {intervals[i][1], 2});
        }

        while(!pq.isEmpty()){
            int pair[] = pq.poll();

            if(pair[1] == 1){
                count++;
            }else{
                count--;
            }

            // tu sochega bhai tujhe to min groups ya platform nikalne the
            // tu to max nikal raha hai. Bhai max ka mtlb yaha par hai ki 
            // kitni bar train timmings intersect hui. Jitni bar intersect
            // humko naya platform chahiye hoga na.
            max = Math.max(count, max);
        }

        return max;
    }
}
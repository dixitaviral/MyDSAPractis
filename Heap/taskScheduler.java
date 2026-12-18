/*
You are given an array of CPU tasks, each labeled with a letter from A to Z, and a number n. Each CPU interval can be idle or allow the completion of one task. Tasks can be completed in any order, but there's a constraint: there has to be a gap of at least n intervals between two tasks with the same label.

Return the minimum number of CPU intervals required to complete all tasks.



Example 1:

Input: tasks = ["A","A","A","B","B","B"], n = 2

Output: 8

Explanation: A possible sequence is: A -> B -> idle -> A -> B -> idle -> A -> B.

After completing task A, you must wait two intervals before doing A again. The same applies to task B. In the 3rd interval, neither A nor B can be done, so you idle. By the 4th interval, you can do A again as 2 intervals have passed.

Example 2:

Input: tasks = ["A","C","A","B","D","B"], n = 1

Output: 6

Explanation: A possible sequence is: A -> B -> C -> D -> A -> B.

With a cooling interval of 1, you can repeat a task after just one other task.

Example 3:

Input: tasks = ["A","A","A", "B","B","B"], n = 3

Output: 10

Explanation: A possible sequence is: A -> B -> idle -> idle -> A -> B -> idle -> idle -> A -> B.

There are only two types of tasks, A and B, which need to be separated by 3 intervals. This leads to idling twice between repetitions of these tasks.

Intution:

1. Bhai dekho ques smjhane ki zrurt ni hai but aao thora smjha deta hu. Ques keh ra hai ki min time me sare task complete karo but jo
    same task hoge unke beech me n time ka gap hona chahiye. To min kitne time me sare task complete kar loge.
2. Abhi ek hidden point bhi hai ques me, man lo n = 2 and task hai (A,B,A,B) to bhai tumne sabse pehle A complete kiya abhi dusra A task
    to 2 unit time bad hi karoge that is n = 2. To beech me tumne kaha chalo ek B task kar lu abhi B ke bad vapas se B task ke liye 2 unit
    wait krna pdega to Abhi tak task hua A B idle.
3. Abhi A ke bad 2 unit time me ek me humne B kar liya and ek idle chor diya, abhi B and idle ke bad vapas A kar skte hai to hua
    A B idle A. Then B ke bad vapas idle A 2 task ho gye to vapas B kar skte hai. Abhi since sare task ho gye to total time laga 5.
4. Abhi isko krne ke do tareeke hai, pehla way complexity n log n, aao dekhe:
    a. To bhai isko krne ke liye tumko freq map banana pdega and PriorityQueue leni pdegi.
    b. Concept ye hai ki jo task sabse zada bar aa ra hai usko pehle finish karo, to thori greedy approach bhi follow hogi iss approach me.
    c. Abhi Simple PQ me map entry push karo with freq. And order it in descending order, to sabse jada freq vala task sabse pehle complete ho.
    d. Bas Abhi while loop jab tak queue empty ni hai, and ek count variable lelo jo count karega ki ek bar n task hi ho usse zada ni.
    e. Abhi tum kahoge n task hi ho mtlb.. bhai mere ham same task dobara ni kar skte but diff task to ek ke bad ek kar skte hai. Correct?
    f. Abhi TUm soch skte less than n task hue to to bhai queue empty ho jaegi to vo check bhi laga lo.
    g. Abhi f vala point acha hai yaad rakhna aage ek cheez batauga, chalo ek nested while loop laga diya with condition count <= n && !queue.isEmpty()
    h. Abhi poll karo queue se, time variable lelo time++ kar do, ki ek task pura ho gaya and map me freq update kar do ki bhai itne me se 1 done hai.
    i. Abhi man lo 1 hi task bacha tha map me and ab freq 0 ho jaegi to vo entry hata do map se. Abhi jab freq minus krna tab still freq map me bachi hai
        that means aage chal kar ye task dobara hoga to ek list lelo temp usme add krte chalo vo task jiski freq abhi 0 ni hui hai.
    j. Abhi hoga kya ya to count > n ho jaega ya fir queue empty ho jaegi, to inner loop khatam ho jaega and uske bad list traverse krke vapas me
        PQ me entry kar do with updated freq.
    k. Ab dekho tumne time++ tab kiya jab queue se poll kiya tha. Man lo n = 3 and count = 3 hai ya 2 hai dono case dekhte hai. To mene upar n = 3
        ka mtlb bataya tha ki curent task complete kiya uske bad 3 slots wait krna hai, to total task ek sath kitne ho skte hai n+1 that 4. And count
        kya tha 2 or 3. Idle time kya hua fir n+1-count. Yahi f vala point refer kar ra hu ki n zada hai but diff num of tasks kam hai to baki time
        idle hoga jo ki iss condition me count hoga. to time += n+1-count;
    l. But bro upar k vale point tum tabhi execute kar skte ho jab temp list empty na ho. Vo isliye kyuki last me jab tmhre pas koi bhi task pending ni bacha hoga
        means sare task ki freq 0 ho gyi hogi tabhi to temp empty hoga, uske bad jitne idle time hai usko kyu count krna hai. Smjhe?
    m. Bas abhi last me return time.


5. Dusra tareeka dekhte hai jo O(n) me ho jaega:
    a. Bhai iski intution smjhte hai pehle ki karege kese. Or ye tareeka brute force se derived hai bas optimal kar diya gaya hai.
    b. Dekho ek cheez to humko karni pdegi jo ki hai ki jo task sabse jada bar aa ra hai usko sabse pehle khatam krne ka try karege.
    c. Abhi sabse pehle to humko frequency map banana pdega so that humko freq pata chale.
    d. Ab approach par aate hai, Man lo hamare pas me A task hai vo 4 bar aa ra hai and n = 2 hai. Us case me humko ye pata chal ra hai
        ki bhai A krne ke bad 2 idle slots hai then vapas A kar skte ho agree?
    e. Abhi un do idle slots me tum or task kar lo if present. But Man lo sirf A present hai tab to bhai aisa kuch banega, agar tum
        idle _(underscore) se represent karo to. A__A__A__A. Agree?
    f. To is case me total time laga 10 agar tum upar vali string characters count karo to. Agree?
    g. Abhi agar man lo hamare pas me B=3 C=1 and D=1 ho to, kya scene hoga aao dekhe.
    h. Dekho sabse zada freq vala tumne sabse pehle kiya, abhi usme gaps kitne hoge idle slots ke, mai sirf gap puch ra na ki slots. To
        vo hoge count of maxFreq - 1. Isko A__A__A__A is string se smjho 4 A hai to gap hue 3, 5 hote to gap hote 4 agree? To gap calcualte
           kese karege maxFreq - 1 gaps right?
    i. Abhi per gap kitne idle slots ho skte hai that is nothing but n given in question. So total gaps kitne hue gaps*n. Agree?
    j. Abhi smjho baat ko in total tmhre pas me after completing task having max freq hoge gaps*n idle slots.
    k. Then tumne second highest freq uthai and check ki freq and gaps me se konsa min hai. Vo kyu kyuki bhai humko n interval to chahiye hi
        and agar man lo freq >= idleSlots (gaps*n) hui to sare slots me ek sath to vo task fill ni karege. To har gap ke beech ek hi bar
           current task fil kar skte hai right?
    l. To bhai idleSlots -= min(gaps, currFreq); To krte jao.
    m. Abhi agar idle slots > 0 that means there are still few slots left to utne hi task and freq bachi hogi for completion so return
        task.length + idleSlots. (Iska proper reason mai likh ni pa ra to agar smjh na aae to youtube dekh lena ek bar)
    n. Abhi else me return task.length;
    o. Also better hoga agar tum freq array banao instead of mao and us array ko sort kar lena and since humko sabse zada freq vala task complete lrna hai
        to peeche se traversa karna starting from 24, kyuki 25 par maxFreq hogi and usi se tumne already gaps and idle slots nikal rakha hai.
    p. sorting krte waqt tumko lgega ki bhai log n or bhi lag raha hai but ni kyuki 26 character fixed length hai to that will be O(1) only.
*/


// greedy PQ Map solution complexity N log n
class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> map = new HashMap();

        for(char c : tasks){
            map.put(c, map.getOrDefault(c, 0)+1);
        }

        PriorityQueue<Pair> queue = new PriorityQueue<>((a,b) -> b.freq()-a.freq());

        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            queue.add(new Pair(entry.getKey(), entry.getValue()));
        }

        int time = 0;

        while(!queue.isEmpty()){
            int count = 0;
            List<Character> temp = new ArrayList();

            while(count <= n && !queue.isEmpty()){
                Pair pair = queue.poll();

                char c = pair.c();

                time++;

                if(map.get(c)-1 == 0){
                    map.remove(c);
                }else{
                    map.put(c, map.get(c)-1);
                    temp.add(c);
                }

                count++;
            }

            for(char c : temp){
                queue.add(new Pair(c, map.get(c)));
            }

            // first test case se smjho isko jab last me A-> 1 and B->1 bachega
            // And also humko pata hona chahiye ki A tast krne ke bad 2 slot wait krna hai
            // dobara A task krne ke liye, to beech me B kar skte ho but wapas A abhi bhi ni
            // kar skte to ek slot empty count hoga. Then vapas A kar paoge.
            // To neech evali condition idle time count kar ri hai. Queue se jab A and B
            // dono nikal jaege and A and B ki frequency 0 ni hogi to to usko temp me add
            // karege and temp me add hone ka mtlb hai ki next cycle me vapas consider hoge
            // to iss case me idle time count kar lo agar koi hai. Abhi idle time count kese karoge
            // mene jese bataya ki A task ho gaya abhi count hua 1 then B task hua count hua 2 abhi
            // then count == n par bhi loop chalega but queue empty hai to bahr. n+1- count krke pata
            // chalega idle timeout ka, n+1 kyu jawab vahi ki A hua then vapas 2 unit time wait karo
            // to total task ek sath hue 3, man lo koi C task hota tab count == 3 ho jata
            // us case me n=2+1-count=3 = 0. to idle time count ni hota.
            if(!temp.isEmpty()){
                time += (n+1-count);
            }
        }

        return time;

    }

}

record Pair(char c, int freq){}


// O(n) optimal solution
// isme sorting ki hai but since array size fixed hai so sorting n log n nahi jaegi O(1) hi rhegi.

class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] map = new int[26];

        for(char c : tasks){
            map[c-'A']++;
        }

        Arrays.sort(map);

        int gaps = map[25]-1;

        int idleSpots = gaps * n;

        for(int i = 24; i >= 0; i--){
            idleSpots -= Math.min(gaps, map[i]);
        }

        if(idleSpots > 0) return tasks.length + idleSpots;

        return tasks.length;
    }

}

/*
The median is the middle value in an ordered integer list. If the size of the list is even, there is no middle value, and the median is the mean of the two middle values.

For example, for arr = [2,3,4], the median is 3.
For example, for arr = [2,3], the median is (2 + 3) / 2 = 2.5.
Implement the MedianFinder class:

MedianFinder() initializes the MedianFinder object.
void addNum(int num) adds the integer num from the data stream to the data structure.
double findMedian() returns the median of all elements so far. Answers within 10-5 of the actual answer will be accepted.


Example 1:

Input
["MedianFinder", "addNum", "addNum", "findMedian", "addNum", "findMedian"]
[[], [1], [2], [], [3], []]
Output
[null, null, null, 1.5, null, 2.0]

Explanation
MedianFinder medianFinder = new MedianFinder();
medianFinder.addNum(1);    // arr = [1]
medianFinder.addNum(2);    // arr = [1, 2]
medianFinder.findMedian(); // return 1.5 (i.e., (1 + 2) / 2)
medianFinder.addNum(3);    // arr[1, 2, 3]
medianFinder.findMedian(); // return 2.0

Intuition:

1. Bhai ye ques hai easy kyuki brute to turnt turnt lag jaega.
2. Bat hai ki tumko log n complexity me solve krna hai, vo kese karoge aao dekhe:
    a. Bhai agar tumko smjh aa gaya intuition to do min ka ques reh jata hai ye.
    b. Abhi tumko karna kya hai, log n me krne ke liye do approach hoti hai
        ya to binary search ya to queue vo bhi PriorityQueue.
    c. Abhi binary search to lagegi ni isme, but since ques keh ra hai ordered that
        means humko sorting ki need hogi and sorting hum do tarah se kar skte hai
        ek n log n via sort method and ek log n with PQ.
    d. Ab socho agar hum do pq lele ek or ascending order me and ek ko descending order
        me order kare. Aao dekhe, stream aai 10, 4, 2, 11, 15, 18, 1.
    e. Abhi above give number stream ka median nikalna hai humko but sort krne ke bad
        PQ storing bad me dekhege man lo ek pq me ascending order me pada hai
        pq1 = 11,15,18 and dusri me pada hai pq2 = 10,4,2,1. Smjhe ek me ascending order me
        and ek me descending order me.
     f. Abhi tumko is puri stream ka median nikalna hai to tum check karoge ki dono queue ka size
        sum even hai ya odd. Agar odd hai to mid element return else mid+(mid-1)/2 return right?
     g. Filhal odd hai to 7/2 nikla 3, lekin lekin PQ me to hum index se fetch hi ni kar skte yrr.
     h. Fir, koi ni bhai agar tum notice karoge and stream ko sort karo to 1,2,4,10,11,15,18 ye banegi
        correct abhi isme 3rd index par hai 10.
     i. Abhi dekho 10 is the peek element of pq2. Idea click hua, abhi man lo even hota pq1 me last me
        add kar dete hai 20. Then peek of both socho 11+10/2 = 10.5. Click hua?
     j. Kuch kuch hua hoga but bro kuch conditions hai vo dekhte hai:
        1. Tumko lag ra hoga asceding descending kar dege ho jaega, but khel ye hai ki descending kisko
            rakhna hai and ascending kisko rakhna hai.
        2. Aao dekhe, upar point h me sorted stream likhi hai and humko pq me bina poll kiye konsa element
            milta hai peek correct? To socho jitne chote numbers hai unko agar hum descending order me
            store kare and then peek le usse to un chote numbers ka max aaega, and bade number jitne hai
            unko hum acsenidng me rakho to unka jo min hoga vo peek par accessible hoga correct.
        3. Yaha tak clear hoga, but tum soch rahe hoge first element konsi pq me jaega kese pata karu, mai kaha
            kuch mat pata karo jab dono pq empty hai to pehle tum kisi me bhi dal do. For example pq1 me dala
        4. But but dusra and baki dalne se pehle check karo ki pq1 ke peek se bada hai agar to pq2 me jaega
            else pq1 me jaega.
        5. Abhi yrr ek or condition bhi to socho, upar jo conditions humne likhi hai usse to ek hi pq
            fill hogi and humko fir vahi dikkat ki index se mid fetch kar ni skte, iska kya kare.
        6. To ha yrr issue to hai, to humko uske liye dono pq's me number distribute krne hoge. Abhi kese distribute kare ye
            dekhte hai.
        7. median kese nikalta hai socho odd hai to total length/2 vala median else mid+mid-1/2, to isse kuch smjh rahe ho
            ki dono pqs me ya to equal numbers ho means unka size diff ya to 0 ho to badhiya size diff agar 0 hai to even length
            agree?
        8. Size length agar odd hai to diff sirf 1 ka hona chahiye usse zada ka ni, kyuki 1 se zada ka hua to ambiguity ni aa jaega
            ki mid fir peek element ni hoga kisi ek pq koi element hoga jo peek ni hai, smjh rahe ho na.
        9. To bas isi ko maintain karna hai ki agar pq1 ka size > pq2 ka size+1 to pq2.add(pq2.poll()) balance kar do, similarly else if
            pq2.size() > pq1.size()+1 then pq1.add(pq2);
      k. bas upar vale rules ka dhyan rakho and last me median method me agar odd hai to dekho konsi pq ka size bada hai uska peek return.
      l. Else even hai to dono peek add and divide by 2. Khatam ques

I know ques smjhna lengthy hai, but free mind se baithoge to kya pata khud se kar lo and agar ni kar pae to smjh to jaoge upar padh kar.

 */

import java.util.PriorityQueue;

class MedianFinder {
    PriorityQueue<Double> min;
    PriorityQueue<Double> max;

    public MedianFinder() {
        max = new PriorityQueue<>((a,b) -> Double.compare(b,a));
        min = new PriorityQueue<>();
    }

    public void addNum(int num) {
        double number = (double)num;

        if(max.isEmpty() && min.isEmpty()){
            max.add(number);
        }else if(max.peek() < number){
            min.add(number);
        }else{
            max.add(number);
        }

        //
        if(max.size() > min.size()+1){
            min.add(max.poll());
        }else if(min.size() > max.size()+1){
            max.add(min.poll());
        }
    }

    public double findMedian() {
        int maxSize = max.size();
        int minSize = min.size();

        if((maxSize+minSize) % 2 != 0){
            return min.size() > max.size() ? min.peek() : max.peek();
        }else{
            return (min.peek()+max.peek())/2;
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */
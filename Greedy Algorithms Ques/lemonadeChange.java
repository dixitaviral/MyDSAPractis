/*
At a lemonade stand, each lemonade costs $5. Customers are standing in a queue to buy from you and order one at a time (in the order specified by bills). Each customer will only buy one lemonade and pay with either a $5, $10, or $20 bill. You must provide the correct change to each customer so that the net transaction is that the customer pays $5.

Note that you do not have any change in hand at first.

Given an integer array bills where bills[i] is the bill the ith customer pays, return true if you can provide every customer with the correct change, or false otherwise.

 

Example 1:

Input: bills = [5,5,5,10,20]
Output: true
Explanation: 
From the first 3 customers, we collect three $5 bills in order.
From the fourth customer, we collect a $10 bill and give back a $5.
From the fifth customer, we give a $10 bill and a $5 bill.
Since all customers got correct change, we output true.
Example 2:

Input: bills = [5,5,10,10,20]
Output: false
Explanation: 
From the first two customers in order, we collect two $5 bills.
For the next two customers in order, we collect a $10 bill and give back a $5 bill.
For the last customer, we can not give the change of $15 back because we only have two $10 bills.
Since not every customer received the correct change, the answer is false.

Intution:

1. Bhai ques easy hai bas simulation kind of hai.
2. Isko aise smjho ki tmhre pas ek dukan ka galla hai and market me sirf 5, 10, 20 ke notes hi hai.
3. Abhi tmko lemonade bechna hai jo ki hai 5 rs ka. To possible changes tmko return krne hoge 
    15, ya fir 5. Agar 10 rs diye to 5 rs return karo and agar 20 diye to 15 return karo.
4. Abhi 5 return krna sorted hai kyuki uska direct note present hai, but 15 kese karoge aao dekhe.
5. 15 ke liye tumko sabse pehle 10 ke note dekhne hoge ki 10 ka present hai ya ni agar present hai
    to 10 ka note do ni to fir 5 ke teen check karo hai ya ni to vo return karo.
6. Agar kisi bhi rate ke liye tmhre pas change present ni hai to return false. Else aisa kuch ni
    mila to return true at last
*/


// below is the solution given and implemented through HashMap, but could be done with 3
// variables as well 

class Solution {
    public boolean lemonadeChange(int[] bills) {
        Map<Integer, Integer> map = new HashMap();

        for(int i = 0; i < bills.length; i++){
            int cur = bills[i];
            if(cur == 5){
                map.put(cur, map.getOrDefault(cur, 0)+1);
            }else if(cur == 10){
                if(map.containsKey(5) && map.get(5) > 0){
                    map.put(cur, map.getOrDefault(cur, 0)+1);
                    map.put(5, map.get(5)-1);
                }else{
                    return false;
                }
            }else{
                if(map.containsKey(10) && map.containsKey(5) &&
                    map.get(10) > 0 && map.get(5) > 0){
                    map.put(10, map.get(10)-1);
                    map.put(5, map.get(5)-1);
                }else if(map.containsKey(5) && map.get(5) >= 3){
                    map.put(5, map.get(5)-3);
                }else{
                    return false;
                }
            }            
        }

        return true;
    }
}
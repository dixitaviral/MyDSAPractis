/*
Given a string s containing only three types of characters: '(', ')' and '*', return true if s is valid.

The following rules define a valid string:

Any left parenthesis '(' must have a corresponding right parenthesis ')'.
Any right parenthesis ')' must have a corresponding left parenthesis '('.
Left parenthesis '(' must go before the corresponding right parenthesis ')'.
'*' could be treated as a single right parenthesis ')' or a single left parenthesis '(' or an empty string "".
 

Example 1:

Input: s = "()"
Output: true
Example 2:

Input: s = "(*)"
Output: true
Example 3:

Input: s = "(*))"
Output: true
Example 4:

Input: s = "("
Output: false

Intution:

1. Bhai ques simple hai bas tumko dimag lagana hai thora.
2. Bracket vala smjh hi gye hoge abhi * ka concept dekhte hai to bhai as per need, * ko tum ( and )
    or empty le skte ho, taki puri string valid ho jae max.
3. Chalo bhai abhi intution dekhe:
    1. Sabse pehli to recursion + dp hai, ki msst count increase and decrease krte raho jab tak ( and 
        ) aae and aage badhao recursion call ko. But jab * aae tab teen possibility hai, aage badho
         agar ( mana hai to count badhao and agar ) mana hai count ghtao and empty mana hai to count
         as it is rakho and teeno me recursion call karo. Plus kuch edge cases honge.
    2. Fir idx and count par dp laga do khatam hai. Iski complexity still n^2 hogi.

    Abhi dekhte hai optimal approach.
    1. Bhai do stack lelo and un dono me store karo do cheeze mtlb ek pair, pair of character and uska
        index.
    2. Theek abhi loop over string and agar ( aae to stack me push with the index. 
    3. Agar * aae to dusre stack me not in same stack, kyuki same stack me * track karna
        dikkat karega. To Dusre stack me * with index.
    4. Agar ) aae to pop from the stack. But but bhai isme agar stack empty hua and ) aa gaya
        agar * na hota to false return ho jata. But since hum * ko ( and ) ya fir empty man skte hai
        to hum check karege ki current ) jis index par hai kya star vale stack ke peek() par
        koi aisa * pada hai kya jo current ) se pehle aaya hai, if yes then pop that star from star
        stack. Smjhe?
    5. Badhiya Abhi tumne star ko ( man liya hai upar vali approach me.
    6. Abhi scene loop khatm hone ke bad ye ho skta hai ki bhai main stack me abhi bhi ( bache ho
        to bhai uske liye vapas ek while loop chalao on main and star stack jab tak dono
        ya koi ek empty na ho jae. for ( pop, pop a star from stack array which is coming after
        ( vo pata chalega kyuki hum index bhi sath me store kar re usse.
    7. Agar koi bhi * ( pehle aaya that means gadbad hai string kyuki bhai pehle aane se hua ye
        ki ya to ye banega (( ya fir )( or simple (. Teeno invalid hai.
    8. Fir bhai vapas last me main stack check kar lo agar empty hai mtlb we are good and return true
        else false. 
    9. Abhi tum kahoge ki bhai star stack kyu ni check kiya kyuki agar usme star bache bhi hai
        to vo empty string count honge to no worries.

        
*/

class Solution {
    public boolean checkValidString(String s) {
        Stack<Pair> stack = new Stack();
        Stack<Pair> star = new Stack();
        
        if(s.charAt(0) == ')') return false;

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);

            if(c == '('){
                stack.push(new Pair('(', i));
            }
            else if(c == '*'){
                star.push(new Pair('*', i));
            }
            else{
                if(!stack.isEmpty() && (stack.peek().c == '(')){
                    stack.pop();
                }else{
                    if(!star.isEmpty()){
                        if(star.peek().idx < i)
                            star.pop();
                    }else{
                        return false;
                    }
                }
            }
        }

        while(!stack.isEmpty() && !star.isEmpty()){
            if(stack.peek().idx < star.peek().idx){
                stack.pop();
                star.pop();
            }else{
                return false;
            }
        }

        if(!stack.isEmpty()){
            return false;
        }

        return true;
    }
}

class Pair{
    char c;
    int idx;

    Pair(char c, int idx){
        this.idx = idx;
        this.c = c;
    }
}
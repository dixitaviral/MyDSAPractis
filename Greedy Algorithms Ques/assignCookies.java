/*
Assume you are an awesome parent and want to give your children some cookies. But, you should give each child at most one cookie.

Each child i has a greed factor g[i], which is the minimum size of a cookie that the child will be content with; and each cookie j has a size s[j]. If s[j] >= g[i], we can assign the cookie j to the child i, and the child i will be content. Your goal is to maximize the number of your content children and output the maximum number.

 

Example 1:

Input: g = [1,2,3], s = [1,1]
Output: 1
Explanation: You have 3 children and 2 cookies. The greed factors of 3 children are 1, 2, 3. 
And even though you have 2 cookies, since their size is both 1, you could only make the child whose greed factor is 1 content.
You need to output 1.
Example 2:

Input: g = [1,2], s = [1,2,3]
Output: 2
Explanation: You have 2 children and 3 cookies. The greed factors of 2 children are 1, 2. 
You have 3 cookies and their sizes are big enough to gratify all of the children, 
You need to output 2.

Intution:

1. Bhai question easy hai bas thora dimag lagana padega chill mind se lagao ho jaega.
2. To bhai scene ye hai ki g array me child ka lalach ya greed di hai ki vo ith bache ko g[i] size
    ya usse badi cookies chahiye. To iss cheez me tumko batana hai ki kitni max cookies return
    kar skte ho.
3. Abhi scene ye hai ki isko solve kese krna hai.
4. Aao intution dekhe:
    a. Bhai dekho brute force iska ye rahega ki g array par tum loop chalao and then
        ek nested loop chalao jo s par chalega and jo cookie in s hai usse jitne kam diff
        hoga g[i] ka vo cookies ith bacche ko milegi and aise krke max cookies nikal skte ho.
    b. But upar vale ki time complexity hogi O(n^2). 
    c. Abhi optimal approach ye hai ki bhai dono arrays ko sort kar do, agar sort kar diya
        to current g[i] check kar karo s[j] se ki agar g[i] <= s[j] to j++ i++ karo. 
    d. Isme else case me kuch ni hoga i++ and j++ har case me hoga kyuki since dono array sorted hai
        to current cookies tum agar abhi vale ko ni de pae to aage aane vale lalchi baccho ko bhi ni
        de paoge kyuki unka lalach abhi vale se bada hoga.
*/

class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int i = 0;
        int j = 0;

        while(i < s.length){
            if(j < g.length){
                if(g[j] <= s[i]){
                    j = j+1;
                }
                i = i+1;
            }else{
                break;
            }
        }

        return j;
    }
}
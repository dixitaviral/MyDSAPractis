/*

The n-queens puzzle is the problem of placing n queens on an n x n chessboard such that no two queens attack each other.

Given an integer n, return the number of distinct solutions to the n-queens puzzle.



Example 1:


Input: n = 4
Output: 2
Explanation: There are two distinct solutions to the 4-queens puzzle as shown.
Example 2:

Input: n = 1
Output: 1


Constraints:

1 <= n <= 9

Intuition:

1. Bhai dekh ques hai n queens. Ye ek chess related problem hai jisme queen jo hai vo place karni hai ek n*n chess board me and tumko
    n queens hi de rakhi hai.
2. Abhi pehle queen ki movement smjh lo ki queen kese chal skti hai, to queen jo hai vo left right up down diagonal left right up down
    kitne bhi steps chal skti hai.
3. Abhi tumko n queens place karni hai n*n chess board par such that koi bhi queen kisi ke raste me na aae.
4. To bhai ye simple backtracking problem hai jiski complexity jaegi O(N!*N^2), aao dekhe intution:
    a. Intution simple hai yrr bas dimaag khula rakhna hai.
    b. Pehle tum kya soch rahe ho ye batata hu, tumko lag ra hoga humko ek cell me rakhne se pehle chalo direction plus charo
        diagonal direction check krni pdegi.
    c. But bro itna over head kyu lena hai, simple rakhte hai na yrr. Agar hum har row ko target banao ki mujhe is row me queen rakhni hai pehle
        to socho tumne abhi jab neeche vali rows me queen rakhi hi ni hai to neeche vali jitni bhi direction hai left right down and diagonal left and
        right ye sab check hi ni krni.
    d. Tum current row me kisi cell me queen rakho and check karo ki agar mai iss cell me queen ko rakhta hu to direction up and digonal up left and up right
        me to koi queen ni hai.
    e. Abhi agar ni hai to next row me queen place karo and same check karo. Abhi agar ye krte krte tum row == n par pohoch jao that means tumne queens place kar
        di hai har row me to count 1 return kar do.
    f. And agar aisa ni hai to matrix me backtrack karo and current cell me jo queen place kari thi vo un do kar do.
    g. Isme intuitive solution likhne ke liye tum col ko in for loop kar lo and row ko in recursion badhao to for every row every col check easily trackkar paoge.
    h. Also isSafe check ke liye tumko ek extra function likhna pdega jo basically given matrix me up up left and up right jakr dekhega ki already koi queen to
        ni hai raste me.
    i. Bas aise hi hoga ye
 */

class Solution {
    public int totalNQueens(int n) {
        int matrix[][] = new int[n][n];

        return solve(matrix, n, 0);
    }


    public int solve(int matrix[][], int n, int row){
        if(row == n) return 1;

        int count = 0;

         for(int col = 0; col < n; col++){
            if(isSafe(matrix, row, col)){
                matrix[row][col] = 1;

                count += solve(matrix, n, row+1);

                matrix[row][col] = 0;
            }
         }

        return count;
    }

    public boolean isSafe(int matrix[][], int row, int col){

        // Upper direction
        for(int i = row-1; i >= 0; i--){
            if(matrix[i][col] == 1) return false;
        }

        // Upper left diagonal
        for(int i = row-1; i >= 0; i--){
            for(int j = col-1; j >= 0; j--){
                if(row-i == col-j){
                    if(matrix[i][j] == 1) return false;
                }
            }
        }

        // Upper right diagonal
        for(int i = row-1; i >= 0; i--){
            for(int j = col+1; j < matrix.length; j++){
                if(row-i == j-col){
                    if(matrix[i][j] == 1) return false;
                }
            }
        }

        return true;
    }
}
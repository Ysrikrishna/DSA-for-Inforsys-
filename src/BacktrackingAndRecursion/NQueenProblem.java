package BacktrackingAndRecursion;

import java.util.*;

public class NQueenProblem {
    static List<List<String>> ans = new ArrayList<>();

    static void solve(int n, int row, char[][] board) {
//        base case
        if (row == n) {
            List<String> temp = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
        }
//     try  placing queen in the every  colum
        for (int col = 0; col < n; col++) {
            if (isSafe(row, col, board, n)) {
//            place queen
                board[row][col] = 'q';
//              recursive coll
                solve(n, row+1, board);

//                backtrack
                board[row][col] = '.';
            }
        }
    }
    static boolean isSafe(int row , int col , char[][] board ,int n){

//        chech upper column
        for(int i=0 ;i<row ;i++){
            if (board[i][col] == 'q') {
                return false;
            }
        }
//        ckeck left diagonal
        int i = row -1;
        int j =col-1;
        while (i>=0 && j>=0){
            if(board[i][j] =='q'){
                return false;
            }
            i--;
            j--;
        }
//        ckeck right  diagonal
        i= row -1;
        j= col+1;
        while (i >= 0 && j<n){
            if(board[i][j] =='q'){
                return false;
            }
            i--;
            j++;
        }
        return true;
    }
    public static void main(String[] args) {

        int n = 4;

        char[][] board = new char[n][n];

        // Fill board with '.'
        for(int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        solve(n, 0, board);

        System.out.println(ans);
    }
}

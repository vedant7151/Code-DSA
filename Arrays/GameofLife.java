// import Concepts.patterns;

// public class GameofLife {

//     public static int count(int [][]board,int i , int j){
//         int totalCount = 0;
//         if (board[i][j] == 1 || board[i][j] == -1) {
//             totalCount++;
//         }

//         return totalCount;
//     }

//     public static int countLive(int board[][] ,int i,int j, int m , int n){
//         int liveNodes = 0;

//         if (i == 0 && j==0) {
//             liveNodes = count(board, i+1, j) + count(board, i, j+1) + count(board, i+1, j+1);
//         }
//         else if(i == m-1 && j==0 ){
//             liveNodes = count(board, i-1, j) + count(board, i, j+1) + count(board, i-1, j-1);
//         }


       


//         return liveNodes;

//     }

//     public static void solve(int [][]board){

//         int m = board.length;
//         int n = board[0].length;
//         for (int i = 0; i < board.length; i++) {
//             for (int j = 0; j < board[0].length; j++) {
//                 int live = countLive(board,i,j, m, n);
//                 if (board[i][j] == 1) {
//                     board[i][j] = (live > 3 || live < 2) ? -1 : 1; 
//                 }

//                 else{
//                     board[i][j] = (live == 3) ? 2:0;
//                 }
//             }
//         }

//         System.out.println("Solution");
//         for (int i = 0; i < board.length; i++) {
//             for (int j = 0; j < board[0].length; j++) {
//                 System.out.print(board[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String[] args) {
//         int board[][] = {{0,1,0} , {0,0,1},{1,1,1} , {0,0,0}};
//         solve(board);
//     }
// }

public class GameofLife {

    public static void main(String[] args) {
        String []bank = {"000","111","000"};
        int total = 0;
        for (String row : bank) {
            
        }

    }
}
public class NQueens {
    
   public static boolean isSafe(char board[][], int row, int col, int n){

        for(int i=0; i<col; i++){
            if(board[row][i]=='Q'){
                return false;
            }


        }

        for(int i=row,j=col; i>=0 &&j>=0; i--, j--){

            if(board[i][j]=='Q'){
                return false;
            }
        }


        for(int i=row,j=col; i<n && j>=0; i++,j--){
            if(board[i][j]=='Q'){
                return false;
            }


        }










    return true;
   }
   
   
   
   
   
   
    public static void solve(char board[][], int col, int n){
            if(col==n){
                for(int i=0; i<n; i++){
                    for(int j=0; j<n; j++){

                        System.out.print(board[i][j]+" ");
                    }
                    System.out.println();
                }

                System.out.println();
                return;


            }
           
           for(int row=0; row<n; row++){
           
           
            if(isSafe(board, row, col, n)){
               
                board[row][col]='Q';
               
                solve(board, col+1, n);
                
                board[row][col]='.';

            }


        }






    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    public static void main(String[] args) {
        int n=4;
        char board[][]=new char[n][n];

        for(int i=0; i<n; i++){

            for(int j=0; j<n; j++){

                board[i][j]='.';
            }
        }

        solve(board, 0, n);
    }
}

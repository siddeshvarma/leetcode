class Solution {
    //boolean check=true;;
    public void solve(char[][] board) {
       
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(i==0 || j==0 || i == board.length-1 || j==board[0].length-1){
                    dfs(board,i,j);
                }
            }
        }
    

         for(int i=1;i<board.length-1;i++){
            for(int j=1;j<board[0].length-1;j++){
                if(board[i][j]=='O'){
                    dfs1(board,i,j);
                }
            }
        }

        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]=='#'){
                    board[i][j]='O';
                }
            }
        }
    
    }
    public void dfs(char[][] board,int i,int j){
        if(i<0 || j<0 || i>board.length-1 || j>board[0].length-1 || board[i][j]!='O'){
            return ;
        } 
        board[i][j]='#';
        dfs(board,i+1,j);
        dfs(board,i-1,j);
        dfs(board,i,j-1);
        dfs(board,i,j+1);
    }


    public void dfs1(char[][] board,int i,int j){
        if(i<0 || j<0 || i>board.length-1 || j>board[0].length-1 || board[i][j]!='O'){
            return;
        } 
        board[i][j]='X';
        dfs1(board,i+1,j);
        dfs1(board,i-1,j);
        dfs1(board,i,j-1);
        dfs1(board,i,j+1);
        
    }
}
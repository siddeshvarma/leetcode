class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]==word.charAt(0)){
                    int index=0;
                    boolean ans=dfs(board,i,j,word,index);
                    if(ans)return true;
                }
            }
        }return false;
    }
    public boolean dfs(char[][] board,int i,int j,String word,int index){
        if(index==word.length()){
            return true;
        }
        if(i<0 || j<0 || i>=board.length || j>=board[0].length || board[i][j]!=word.charAt(index)){
            return false;
        }
        char ch=board[i][j];
        board[i][j]='#';
        boolean temp1=dfs(board,i+1,j,word,index+1);
        boolean temp2=dfs(board,i,j+1,word,index+1);
        boolean temp3=dfs(board,i-1,j,word,index+1);
        boolean temp4=dfs(board,i,j-1,word,index+1);
        board[i][j]=ch;

        return temp1 || temp2 || temp3 || temp4;

    }
}
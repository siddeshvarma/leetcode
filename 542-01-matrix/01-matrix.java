class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int row=mat.length;
        int col=mat[0].length;
        Queue<int[]>q=new LinkedList<>();
        int[][]dist=new int[row][col];

        for(int i=0;i<row;i++){
            Arrays.fill(dist[i],-1);
        }

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(mat[i][j]==0){
                    dist[i][j]=0;
                    q.offer(new int[]{i,j});
                }
            }
        }

        int Drow[]={-1,1,0,0};
        int Dcol[]={0,0,-1,1};

        while(!q.isEmpty()){
            int[] arr=q.poll();
            int row1=arr[0];
            int col1=arr[1];

            for(int i=0;i<4;i++){
                int nextRow=row1+Drow[i];
                int nextCol=col1+Dcol[i];
                if(nextRow>=0 && nextCol>=0 && nextRow<row && nextCol<col && dist[nextRow][nextCol]==-1){
                    dist[nextRow][nextCol]=dist[row1][col1]+1;
                    q.offer(new int[]{nextRow,nextCol});
                }
            }
        }
        return dist;

    }
}
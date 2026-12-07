class Solution {
    int[] dx={-1,0,1,0};
    int[] dy={0,1,0,-1};
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        Queue<int[]>q=new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                }
            }
        }
        int ans=0;
        while(!q.isEmpty()){
            int size=q.size();
            int temp=0;
            while(size--> 0){
                int[] p=q.poll();
                int x=p[0];
                int y=p[1];
                for(int i=0;i<4;i++){
                    int newx=x+dx[i];
                    int newy=y+dy[i];
                    while(newx>=0 && newx<m && newy>=0 && newy<n && grid[newx][newy]==1){
                        grid[newx][newy]=2;
                        temp=1;
                        q.add(new int[]{newx,newy});
                    }
                }
            }
            ans+=temp;
        }
        for(int row[]:grid){
            for(int r:row){
                if(r==1){
                    return -1;
                }
            }
        }
        return ans;
    }
}
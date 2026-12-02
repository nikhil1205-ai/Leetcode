class Solution {
    void solve(char[][] grid ,int i,int j,boolean vis[][]){
        Queue<int[]> que=new LinkedList<>();
        int n=grid.length,m=grid[0].length;
        que.add(new int[]{i,j});
        vis[i][j]=true;
        int[][] dist={{0,1},{0,-1},{1,0},{-1,0}};
        while(!que.isEmpty()){
             int[] curr=que.remove();
             for(int[] d:dist){
                int er=d[0]+curr[0];
                int ec=d[1]+curr[1];

                if(er>=0 && er<n && ec>=0 && ec<m && !vis[er][ec] && grid[er][ec]=='1'){
                    que.add(new int[]{er,ec});
                    vis[er][ec]=true;
                }
             }

        }
    }

    public int numIslands(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        boolean vis[][]= new boolean[n][m];
        int ans=0; 
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!vis[i][j] && grid[i][j]=='1'){
                    solve(grid,i,j,vis);
                    ans++;
                }
            }
        } 

        return ans;
    }
}
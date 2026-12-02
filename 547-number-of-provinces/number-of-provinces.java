class Solution {

    void dfs(int[][] adj, int src, boolean[] vis) {
        vis[src] = true;
        System.out.print(src + " ");

        for(int i = 0; i < adj.length; i++) {
            if(adj[src][i] == 1 && !vis[i]) {
                dfs(adj, i, vis);
            }
        }
    }


    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        boolean[] vis=new boolean[n*n];
        int ans=0;
        for(int i=0;i<n;i++){
          if(!vis[i]){
            dfs(isConnected,i,vis);
            ans++;
          }
        }

        return ans;
        
    }
}
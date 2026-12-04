class Solution {
    public int countPaths(int n, int[][] roads) {
        int MOD = 1000000007;
        ArrayList<ArrayList<int[]>> adj=new ArrayList<>();
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        for(int[] edge:roads){
            adj.get(edge[0]).add(new int[]{edge[1],edge[2]});
            adj.get(edge[1]).add(new int[]{edge[0],edge[2]});
        }
        long dist[]=new long[n];
        Arrays.fill(dist,Long.MAX_VALUE);
        dist[0]=0;
        boolean[] vist=new boolean[n];
        PriorityQueue<long[]> que=new PriorityQueue<>(
            (a,b) -> Long.compare(a[1],b[1])
        );

        que.add(new long[]{0,0});
        long[] dp = new long[n];
        dp[0] = 1;

        while(!que.isEmpty()){
          long[] curr=que.remove();
          int u = (int) curr[0];
          long d = curr[1];

          if(d > dist[u]) continue;

            for(int[] edge : adj.get(u)) {
                int v = edge[0];
                int wt = edge[1];

                if(dist[v] > dist[u] + wt) {
                    dist[v] = dist[u] + wt;
                    dp[v] = dp[u];
                    que.add(new long[]{v, dist[v]});
                }
                else if(dist[u] + wt == dist[v]) {
                    dp[v] = (dp[v] + dp[u]) % MOD;
                }

            }

        }

        return (int)dp[n - 1];
    
        
    }
}
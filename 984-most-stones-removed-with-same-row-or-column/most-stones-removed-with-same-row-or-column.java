class Solution {

    int dfs(ArrayList<ArrayList<Integer>> adj,boolean[] vis,int src,int node){
        vis[src]=true;
        node++;
        for(int i=0;i<adj.get(src).size();i++){
           if(!vis[adj.get(src).get(i)]){
              node=dfs(adj,vis,adj.get(src).get(i),node);
           }
        }
        return node;
    }
    public int removeStones(int[][] stones) {
      ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
      for(int j=0;j<stones.length;j++) adj.add(new ArrayList<>());
      for(int i=0;i<stones.length;i++){
         int[] curr=stones[i];
         for(int j=i+1;j<stones.length;j++){
           if(curr[0]==stones[j][0] || curr[1]==stones[j][1]){    
             adj.get(i).add(j);
             adj.get(j).add(i);
           }
         }
      }
      boolean vis[] = new boolean[stones.length];
      int ans=0;
      for(int i=0;i<stones.length;i++){
         if(!vis[i]){
            int n=dfs(adj,vis,i,0);
            ans+=n-1;
         }
       
      }
      return ans;
    }
}
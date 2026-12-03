class Solution {
    public boolean isBipartite(int[][] graph) {
        HashMap<Integer,Character> map=new HashMap<>();
        Queue<Integer> que=new LinkedList<>();

        for(int i=0;i<graph.length;i++){
            if(map.containsKey(i)) continue;

            que.add(i);
            map.put(i,'A');

            while(!que.isEmpty()){
                int curr=que.remove();
                char set=map.get(curr);

                for(int neigh: graph[curr]){
                    if(map.containsKey(neigh)){
                        if(map.get(neigh)==set) return false;
                    }else{
                        map.put(neigh,(set=='A')? 'B' : 'A');
                        que.add(neigh);
                    }

                    
                }
            }
        }

        return true;
    }
}
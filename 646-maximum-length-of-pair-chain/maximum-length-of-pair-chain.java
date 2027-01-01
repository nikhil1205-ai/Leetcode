class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs,Comparator.comparing(o->o[1]));
        int max=-1001;
        int ans=0;
        for(int[] arr:pairs){
            if(arr[0]>max){
               ans++;
               max=arr[1];
            }
        }
        return ans;
    }
}
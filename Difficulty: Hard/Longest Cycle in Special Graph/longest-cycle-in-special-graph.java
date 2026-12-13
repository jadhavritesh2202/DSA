class Solution {
    int[] vis;
    int ans=-1;
    int[] depth;
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int V=adj.size();
        vis=new int[V];
        Arrays.fill(vis,0);
        depth=new int[V];
        Arrays.fill(depth,0);
        
        for(int i=0;i<V;i++){
            if(vis[i]==0){
                dfs(i,0,adj);
            }
        }
        return ans;
        
    }
    public void dfs(int node,int d,ArrayList<ArrayList<Integer>> adj){
        vis[node]=1;
        depth[node]=d;
        
        for(int neigh:adj.get(node)){
             if(vis[neigh]==0){
                 dfs(neigh,d+1,adj);
             }else if(vis[neigh]==1){
                 ans=Math.max(ans,d+1-depth[neigh]);
             }
        }
        vis[node]=2;
    }
}
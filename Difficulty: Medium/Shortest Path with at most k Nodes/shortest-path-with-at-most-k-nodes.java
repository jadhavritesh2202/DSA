class Pair{
    int node;
    int dist;
    Pair(int node,int dist){
        this.node=node;
        this.dist=dist;
    }
}
class Solution {
    
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        // code here
        
        //convert to adj list
        ArrayList<ArrayList<Pair>> adj=new ArrayList<>();
        
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        
        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];
            int wt=edge[2];
            adj.get(u).add(new Pair(v,wt));
        }
        
        int[] distance=new int[V];
        Arrays.fill(distance,Integer.MAX_VALUE);
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(src,0));
        int steps=0;
        distance[src]=0;
        while(!q.isEmpty() && steps<=k){
            steps++;
            int size=q.size();
            while(size-->0){
                 Pair pair=q.poll();
                 int node=pair.node;
                 int cost=pair.dist;
                 
                 for(Pair neigh:adj.get(node)){
                     int ele=neigh.node;
                     int wt=neigh.dist;
                     
                     if(cost+wt<distance[ele]){
                         distance[ele]=cost+wt;
                         q.add(new Pair(ele,cost+wt));
                     }
                 }
                 
            }
            
        }
        
        return distance[dst]==Integer.MAX_VALUE?-1:distance[dst];
        
        
    }
}
class Pair{
    int node;
    int parent;
    Pair(int node,int parent){
        this.node=node;
        this.parent=parent;
    }
}
class Solution {
    public boolean isTree(int V, int[][] edges) {
        // code here
        
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        
        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];
            
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        
        boolean[] visit=new boolean[V];
        Queue<Pair> q=new LinkedList<>();
        visit[0]=true;
        q.add(new Pair(0,-1));
        
        while(!q.isEmpty()){
            Pair pair=q.poll();
            int node=pair.node;
            int parent=pair.parent;
            for(int neigh:adj.get(node)){
                if(!visit[neigh]){
                    q.add(new Pair(neigh,node));
                    visit[neigh]=true;
                }else if(neigh!=parent){
                    return false;
                }
            }
        }
        
        for (boolean v : visit) {
            if (!v) return false;
        }
        return true;
        
        
    }
}
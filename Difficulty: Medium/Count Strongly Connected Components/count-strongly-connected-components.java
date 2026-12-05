class Solution {
    void dfs1(int node,boolean[] visit,ArrayList<ArrayList<Integer>> adj,Stack<Integer> stk){
        visit[node]=true;
        
        for(int neigh:adj.get(node)){
            if(!visit[neigh]){
                dfs1(neigh,visit,adj,stk);
            }
        }
        stk.push(node);
    }
    
    void dfs2(int node,boolean[] visit,ArrayList<ArrayList<Integer>> reverseAdj)
    {
        visit[node]=true;
        for(int neigh:reverseAdj.get(node)){
            if(!visit[neigh]){
                dfs2(neigh,visit,reverseAdj);
            }
        }
    }
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int V=adj.size();
        boolean[] visit=new boolean[V];
        Stack<Integer> stk=new Stack<>();
        
        //step1: first DFS
        for(int i=0;i<V;i++){
            if(!visit[i]){
                dfs1(i,visit,adj,stk);
            }
        }
        
        //reverse the graph
        ArrayList<ArrayList<Integer>> reverseAdj=new ArrayList<>();
        for(int i=0;i<V;i++){
            reverseAdj.add(new ArrayList<>());
        }
        
        for(int i=0;i<V;i++){
            for(int neigh:adj.get(i)){
                reverseAdj.get(neigh).add(i);//reverse edge
            }
        }
        
        //reseat visited
        visit=new boolean[V];
        
        //dfs of count sccs
        int cnt=0;
        while(!stk.isEmpty()){
            int node=stk.pop();
            if(!visit[node]){
                dfs2(node,visit,reverseAdj);
                cnt++;
            }
        }
        return cnt;
        
    }
}
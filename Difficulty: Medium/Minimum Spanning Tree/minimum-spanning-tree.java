class Pair {
    int node;
    int weight;

    Pair(int node, int weight) {
        this.node = node;
        this.weight = weight;
    }
}
class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
        int V=adj.size();
        
       PriorityQueue<Pair> pq = new PriorityQueue<>(
           (a, b) -> Integer.compare(a.weight, b.weight)
       );
     
        boolean[] visit=new boolean[V];
        pq.add(new Pair(0,0));
        
        int sum=0;
        
        while(!pq.isEmpty()){
            Pair pair=pq.poll();
            int node=pair.node;
            int wt=pair.weight;
            if(visit[node]) continue;
            visit[node]=true;
            sum+=wt;
            
            for(ArrayList<Integer> neigh : adj.get(node)) {
                int neighbour = neigh.get(0);
                int cost = neigh.get(1);
                
                if(!visit[neighbour]){
                    pq.add(new Pair(neighbour,cost));
                }
            }
        }
        return sum;
        
    }
}
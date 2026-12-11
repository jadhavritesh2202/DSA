class Solution {

    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();

        int[] first = bfs(0, adj);

        int farthest = 0;
        for (int i = 0; i < V; i++) {
            if (first[i] > first[farthest]) {
                farthest = i;
            }
        }

        int[] second = bfs(farthest, adj);

        int diameter = 0;
        for (int dist : second) {
            diameter = Math.max(diameter, dist);
        }

        return diameter;
    }

    public int[] bfs(int src, ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();

        int[] dist = new int[V];
        Arrays.fill(dist, -1);

        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        dist[src] = 0;

        while (!q.isEmpty()) {
            int node = q.poll();

            for (int neigh : adj.get(node)) {
                if (dist[neigh] == -1) {
                    dist[neigh] = dist[node] + 1;
                    q.add(neigh);
                }
            }
        }

        return dist;
    }
}
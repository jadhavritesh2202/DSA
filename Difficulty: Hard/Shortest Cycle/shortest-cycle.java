class Solution {
  public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
    // Code here
    int n = adj.size();
    int ans = Integer.MAX_VALUE;
    for (int i = 0; i < n; i++) {
      int[] dist = new int[n];
      Arrays.fill(dist, -1);
      int[] parent = new int[n];
      Arrays.fill(parent, -1);

      Queue<Integer> q = new LinkedList<>();

      dist[i] = 0;
      q.add(i);
      while (!q.isEmpty()) {
        int node = q.poll();
        for (int neigh : adj.get(node)) {
          if (dist[neigh] == -1) {
            dist[neigh] = dist[node] + 1;
            parent[neigh] = node;
            q.add(neigh);
          } else if (parent[node] != neigh) {
            ans = Math.min(ans, dist[neigh] + dist[node] + 1);
          }
        }
      }
    }

    return ans == Integer.MAX_VALUE ? -1 : ans;
  }
}
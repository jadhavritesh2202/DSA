class Solution {
  public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
    // code here

    int V = adj.size();
    Queue<Integer> q = new LinkedList<>();
    boolean[] visit = new boolean[V];
    q.add(0);
    visit[0] = true;
    int level = 0;

    while (!q.isEmpty()) {
      int size = q.size();
      for (int i = 0; i < size; i++) {
        int node = q.poll();
        if (node == x) {
          return level;
        }
        for (int neigh : adj.get(node)) {
          if (!visit[neigh]) {
            q.add(neigh);
            visit[neigh]=true;
          }
        }
      }
      level++;
    }
    return -1;
  }
}
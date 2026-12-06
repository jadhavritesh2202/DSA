class Solution {
  public ArrayList<ArrayList<Integer>>
  findAncestors(ArrayList<ArrayList<Integer>> adj) {
    // Code here
    ArrayList<ArrayList<Integer>> reverseGraph = new ArrayList<>();
    int V = adj.size();
    for (int i = 0; i < V; i++) {
      reverseGraph.add(new ArrayList<>());
    }

    for (int i = 0; i < V; i++) {
      for (int neigh : adj.get(i)) {
        reverseGraph.get(neigh).add(i);
      }
    }

    ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

    for (int j = 0; j < V; j++) {
      bfs(j, reverseGraph, ans);
    }

    return ans;
  }
  private void bfs(int node, ArrayList<ArrayList<Integer>> reverseGraph,
                   ArrayList<ArrayList<Integer>> ans) {
    Queue<Integer> q = new LinkedList<>();
    boolean[] visit = new boolean[reverseGraph.size()];
    q.add(node);
    visit[node] = true;
    ArrayList<Integer> list = new ArrayList<>();

    while (!q.isEmpty()) {
      int val = q.poll();
      for (int neigh : reverseGraph.get(val)) {
        if (!visit[neigh]) {
          visit[neigh] = true;
          list.add(neigh);
          q.add(neigh);
        }
      }
    }
    Collections.sort(list);
    ans.add(list);
  }
}
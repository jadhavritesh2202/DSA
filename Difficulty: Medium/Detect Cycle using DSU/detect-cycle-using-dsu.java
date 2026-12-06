class Solution {
  public boolean detectCycle(ArrayList<ArrayList<Integer>> adj) {
    // code here
    int n = adj.size();

    int[] parent = new int[n];

    for (int i = 0; i < n; i++) {
      parent[i] = i;
    }

    for (int u = 0; u < n; u++) {
      for (int v : adj.get(u)) {
        if (u <= v) {
          int parent_u = find(u, parent);
          int parent_v = find(v, parent);

          if (parent_u == parent_v)
            return true;

          union(parent_u, parent_v, parent);
        }
      }
    }
    return false;
  }
  public void union(int parent_x, int parent_y,int[] parent) {
    if (parent_x != parent_y) {
      parent[parent_x] = parent_y;
    }
  }
  public int find(int idx, int[] parent) {
    if (idx == parent[idx]) {
      return idx;
    }
    return parent[idx] = find(parent[idx], parent);
  }
}
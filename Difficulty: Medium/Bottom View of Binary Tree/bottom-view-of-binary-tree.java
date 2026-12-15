/*
Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;

    }
}
*/
class Pair {
  Node node;
  int dist;
  Pair(Node node, int dist) {
    this.node = node;
    this.dist = dist;
  }
}

class Solution {
  public ArrayList<Integer> bottomView(Node root) {
    // code here
    ArrayList<Integer> list = new ArrayList<>();
    if (root == null)
      return list;
    TreeMap<Integer, ArrayList<Integer>> map = new TreeMap<>();

    Queue<Pair> q = new LinkedList<>();
    q.add(new Pair(root, 0));

    while (!q.isEmpty()) {
      Pair pair = q.poll();
      Node node = pair.node;
      int dist = pair.dist;

      map.putIfAbsent(dist, new ArrayList<>());
      map.get(dist).add(node.data);

      if (node.left != null) {
        q.add(new Pair(node.left, dist - 1));
      }
      if (node.right != null) {
        q.add(new Pair(node.right, dist + 1));
      }
    }
    for (ArrayList<Integer> values : map.values()) {
      list.add(values.get(values.size() - 1));
    }
    return list;
  }
}
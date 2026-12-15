/* Structure of binary tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}*/

class Pair {
    Node node;
    int dist;

    Pair(Node node, int dist) {
        this.node = node;
        this.dist = dist;
    }
}

class Solution {
  public ArrayList<ArrayList<Integer>> verticalOrder(Node root) {
    // code here
    
    ArrayList<ArrayList<Integer>> res=new ArrayList<>();
    if (root == null)
      return res;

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
    
    for(ArrayList<Integer> list:map.values()){
        res.add(list);
    }
    return res;
  }
  
}
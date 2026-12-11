/* Structure of a Binary Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;
    public Node(int val) {
        data = val;
        left = right = null;
    }
}*/

class Solution {
  public List<Integer> reverseLevelOrder(Node root) {
    // code here
    List<Integer> list = new LinkedList<>();

    Queue<Node> q = new LinkedList<>();
    q.add(root);

    while (!q.isEmpty()) {

      Node node = q.poll();
      list.add(node.data);

      if (node.right != null)
        q.add(node.right);

      if (node.left != null)
        q.add(node.left);
    }

    Collections.reverse(list);
    return list;
  }
}
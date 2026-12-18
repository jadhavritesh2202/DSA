/* Structure of binary tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        this.data = val;
        left = right = null;
    }
}
}*/

class Solution {
    Node lca(Node root, int n1, int n2) {
        // code here
        
        if(root==null || root.data==n1 || root.data==n2){
            return root;
        }
        
        Node Left=lca(root.left,n1,n2);
        Node right=lca(root.right,n1,n2);
        
        if(Left!=null && right!=null){
            return root;
        }
        
        return Left!=null?Left:right;
        
    }
}
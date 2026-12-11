/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}*/

class Solution {
    public int height(Node root) {
        // code here
        if(root==null) return -1;
        int l=1+height(root.left);
        int r=1+height(root.right);
        
        return Math.max(l,r);
    }
}
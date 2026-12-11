/* Structure of binary tree node
class Node {
    int data;
    Node left, right;

    Node(int d)
    {
        data = d;
        left = right = null;
    }
}*/

class Solution {
    boolean flag;
    public boolean isBalanced(Node root) {
        // code here
        flag=true;
         solve(root);
         return flag;
        
    }
    public int solve(Node root){
        if(root==null) return -1;
        
        int left=solve(root.left);
        int right=solve(root.right);
        
        if(Math.abs(left-right)>1){
              flag=false;
              
        }
        return 1+Math.max(left,right);
        
    }
}
/* Structure of binary tree node
class Node{
    int data;
    Node left, right;
    Node(int val){
        data = val;
        left = right = null;
    }
}*/

class Solution {
    int res;
    int findMaxSum(Node root) {
        // code here
         res=Integer.MIN_VALUE;
        
        solve(root);
        
        return res;
    }
    public int solve(Node root){
        if(root==null) return 0;
        
        int l=solve(root.left);
        int r=solve(root.right);
        
        int temp=Math.max(root.data,root.data+Math.max(l,r));
        // Maximum path passing through current node
        int ans=Math.max(temp,root.data+l+r);
        res=Math.max(res,ans);
        return temp;
    }
    
}
/* Structure of binary tree node
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left = right = null;
    }
}*/
class Solution {
    public ArrayList<Integer> diagonal(Node root) {
        // code here
        
        ArrayList<Integer> list=new ArrayList<>();
        if(root==null) return list;
        Queue<Node> q=new LinkedList<>();
        Node temp=root;
        
        while(temp!=null){
            list.add(temp.data);
            
            if(temp.left!=null){
                q.add(temp.left);
            }
            
            if(temp.right!=null){
                temp=temp.right;
            }
            else{
                if(!q.isEmpty()){
                temp=q.poll();
                }else{
                    temp=null;
                }
            }
            
        } 
        return list;
        
        
        
    }
}
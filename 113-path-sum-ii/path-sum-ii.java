/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans=new ArrayList<>();
          solve(root,targetSum,ans,new ArrayList<>());

          return ans;


    }
    public void solve(TreeNode root,int k,List<List<Integer>> ans,ArrayList<Integer> list){
        if(root==null) return;
          list.add(root.val);
          k=k-root.val;
        if(root.left==null && root.right==null){
            if(k==0){
                ans.add(new ArrayList<>(list));
            }
            list.remove(list.size()-1);
            return;
        }


       
        solve(root.left,k,ans,list);
        solve(root.right,k,ans,list);
        list.remove(list.size()-1);

    }
}
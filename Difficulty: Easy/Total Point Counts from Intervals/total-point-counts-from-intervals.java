class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        // code here
      int[] res=new int[n];
 
      for(int[] arr:intervals){
          int l=arr[0];
          int r=arr[1];
          int cnt=arr[2];
          
          res[l]+=cnt;
          
          if(r+1<n){
              res[r+1]-=cnt;
          }
        
      }
      
      //prefix
      
      for(int i=1;i<n;i++){
          res[i]=res[i]+res[i-1];
      }
      return res;
    }
}
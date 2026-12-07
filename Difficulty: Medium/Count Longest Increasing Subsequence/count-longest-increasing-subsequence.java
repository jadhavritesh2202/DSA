class Solution {
    public int numberofLIS(int arr[]) {
        // Code here
        int n=arr.length;
        int[] dp=new int[n];
        int[] cnt=new int[n];
        Arrays.fill(dp,1);
        Arrays.fill(cnt,1);
        int max=Integer.MIN_VALUE;
        for(int idx=0;idx<n;idx++){
            for(int prev=0;prev<idx;prev++){
                
                if(arr[idx]>arr[prev] && 1+dp[prev]>dp[idx]){
                    dp[idx]=1+dp[prev];
                    cnt[idx]=cnt[prev];
                }else if(arr[idx]>arr[prev] && 1+dp[prev]==dp[idx]){
                    cnt[idx]+=cnt[prev];
                }
            }
            max=Math.max(max,dp[idx]);
        }
        
        int count=0;
        for(int i=0;i<n;i++){
            if(dp[i]==max){
                count+=cnt[i];
            }
            
        }
      
        return count;
        
    }
}
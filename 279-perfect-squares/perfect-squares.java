class Solution {
    int[][] dp;
    public int numSquares(int n) {
          int count=0;
        for(int i=1;i*i<=n;i++){
            count++;
        }
        dp=new int[count][n+1];
        for(int[] dp1:dp){
            Arrays.fill(dp1,-1);
        }
        int[] ps=new int[count];
        for(int i=1;i*i<=n;i++){
            ps[i-1]=i*i;
        }
        return solve(count-1,n,ps);

    }
    public int solve(int idx,int n,int[] arr){
        if(idx==0){
            return n;
        }

        if(dp[idx][n]!=-1) return dp[idx][n];

        int notPick=solve(idx-1,n,arr);
        int Pick=Integer.MAX_VALUE;
        if(arr[idx]<=n){
            Pick=1+solve(idx,n-arr[idx],arr);
        }
        return dp[idx][n]=Math.min(notPick,Pick);
    }
}
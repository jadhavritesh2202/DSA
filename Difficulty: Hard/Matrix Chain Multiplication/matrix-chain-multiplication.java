class Solution {
    static int[][] dp;
    static int matrixMultiplication(int arr[]) {
        // code here
        int n=arr.length;
        dp=new int[n+1][n+1];
        for(int[] num:dp){
            Arrays.fill(num,-1);
        }
        return solve(arr,1,n-1);
        
    }
    public static int solve(int[] arr,int i,int j){
        if(i>=j){
            return 0;
        }
        if(dp[i][j]!=-1) return dp[i][j];
        int min = Integer.MAX_VALUE;
        for(int k=i;k<=j-1;k++){
            int tempAns=solve(arr,i,k)+solve(arr,k+1,j)+arr[i-1]*arr[k]*arr[j];
            min=Math.min(min,tempAns);
        }
        return dp[i][j]=min;
    }
}
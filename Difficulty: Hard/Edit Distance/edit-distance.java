class Solution {
    int[][] dp;
  public int editDistance(String s1, String s2) {
    // code here

    int n = s1.length();
    int m = s2.length();
    dp=new int[n][m];
    for(int[] dp1:dp){
        Arrays.fill(dp1,-1);
    }

    return helper(n - 1, m - 1, s1, s2);
  }
  private int helper(int i, int j, String s1, String s2) {
    if (i < 0)
      return j + 1;
    if (j < 0)
      return i + 1;
     if(dp[i][j]!=-1) return dp[i][j];
    if (s1.charAt(i) == s2.charAt(j)) {
      return 0 + helper(i - 1, j - 1, s1, s2);
    }
    int insert = 1 + helper(i, j - 1, s1, s2);
    int delete = 1 + helper(i - 1, j, s1, s2);
    int replace = 1 + helper(i - 1, j - 1, s1, s2);

    return dp[i][j]=Math.min(insert, Math.min(delete, replace));
  }
}
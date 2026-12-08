class Solution {
  int[][] dp;
  public int palPartition(String s) {
    // code here
    int n = s.length();
    dp = new int[n + 1][n + 1];
    for (int[] num : dp) {
      Arrays.fill(num, -1);
    }
    return solve(s, 0, n - 1);
  }
  public int solve(String s, int i, int j) {
    if (i == j)
      return 0;
    if (dp[i][j] != -1)
      return dp[i][j];
    if (isPalindrome(s, i, j))
      return 0;
    int ans = Integer.MAX_VALUE;
    for (int k = i; k <= j - 1; k++) {
      

        if (isPalindrome(s, i, k)) {

          int tempAns = 1 + solve(s, k + 1, j);

          ans = Math.min(ans, tempAns);
        }
      }
    
    return dp[i][j] = ans;
  }
  public boolean isPalindrome(String s, int i, int j) {
    while (i <= j) {
      if (s.charAt(i) != s.charAt(j)) {
        return false;
      }
      i++;
      j--;
    }
    return true;
  }
}
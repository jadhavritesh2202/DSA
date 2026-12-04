class Solution {
  static final long mod = 1000000007;
  public int sequence(int n) {
    // code here
    return (int)helper(1, n, 1);
  }
  public long helper(int idx, int n, int curr) {
    if (idx > n)
      return 0;
    long product = 1;

    for (int j = 0; j < idx; j++) {
      product = (product * curr) % mod;
      curr++;
    }

    long next = helper(idx + 1, n, curr);

    return (product + next) % mod;
  }
};
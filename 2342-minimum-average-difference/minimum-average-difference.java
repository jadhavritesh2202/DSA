
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return 0;

        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long first = 0;
        long diff = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            first += nums[i];

            long avg1 = first / (i + 1);

            long second = total - first;

            long avg2 = second;

            if ((n - i - 1) != 0) {
                avg2 = second / (n - i - 1);
            }

            if (Math.abs(avg1 - avg2) < diff) {
                ans = i;
                diff = Math.abs(avg1 - avg2);
            }
        }

        return ans;
    }
}

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        // int[] res = new int[n];

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
             map.put(nums[i],i);
        }

        for (int[] oper : operations) {
            int val = oper[0];
            int toVal = oper[1];

            int idx=map.get(val);
            map.remove(val);
            map.put(toVal,idx);
            nums[idx]=toVal;


        }
        return nums;

    }
}
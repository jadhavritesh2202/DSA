class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        ArrayList<Integer> list=new ArrayList<>();
        list.add(presum[0]);
       
        for(int i=1;i<presum.length;i++){
            int res=presum[i]-presum[i-1];
            list.add(res);
        }
        return list;
    }
}
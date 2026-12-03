class Solution {
  public ArrayList<Integer> filterByDigits(int[] arr) {
    // code here
    ArrayList<Integer> list = new ArrayList<>();
    int n = arr.length;

    for (int i = 0; i < n; i++) {
      if (isPresent(arr[i])) {
        list.add(arr[i]);
      }
    }
    if (list.isEmpty()) {
      list.add(-1);
    }
    return list;
  }
  public boolean isPresent(int num) {

    while (num > 0) {
      int rem = num % 10;
      if (rem != 1 && rem != 2 && rem != 3) {
        return false;
      }
      num = num / 10;
    }
    return true;
  }
}

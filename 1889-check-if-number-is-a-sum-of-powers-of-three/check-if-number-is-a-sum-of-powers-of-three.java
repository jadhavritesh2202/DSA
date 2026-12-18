class Solution {
    public boolean checkPowersOfThree(int n) {

    //     return solve(0,n);
    // }
    // public boolean solve(int idx,int n){
           
    //       //base case
    //       if(n==0){
    //         return true;
    //       }
    //       int power=1;
    //       for(int i=0;i<idx;i++){
    //         power*=3;
    //       }
    //       if(power>n){
    //         return false;
    //       }

    //       boolean take = solve(idx + 1, n - power);
    //       boolean notTake=solve(idx+1,n);
    //       return take||notTake;

          while(n>0){
            if(n%3==2) return false;
            n=n/3;
          }
          return true;
    }
}
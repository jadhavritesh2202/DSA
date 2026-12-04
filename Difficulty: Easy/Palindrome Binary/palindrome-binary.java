class Solution {
    public boolean isBinaryPalindrome(int n) {
        // code here
        StringBuilder sb=new StringBuilder();
        
        int num=n;
        while(num>0){
            int rem=num%2;
            sb.append(rem);
            num/=2;
        }
        
        if(isPalindrome(sb.toString())){
            return true;
        }
        return false;
    }
    public boolean isPalindrome(String s){
        int i=0,j=s.length()-1;
        
        while(i<=j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;j--;
        }
        return true;
    }
    
};
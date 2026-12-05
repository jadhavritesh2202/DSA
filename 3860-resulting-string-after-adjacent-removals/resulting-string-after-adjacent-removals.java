class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        Stack<Character> stk=new Stack<>();

        for(char ch:s.toCharArray()){
            if(stk.isEmpty()){
                stk.push(ch);
            }else{
                //check stk peak not adjcent to current ch
                char ch1=stk.peek();
                if(Math.abs(ch1-ch)==1 || Math.abs(ch1-ch)==25){
                    stk.pop();
                }else{
                    stk.push(ch);
                }
            }
        }
        if(stk.isEmpty()){
            return sb.toString();
        }
        while(!stk.isEmpty()){
            sb.append(stk.pop());
        }
        return sb.reverse().toString();

    }
}
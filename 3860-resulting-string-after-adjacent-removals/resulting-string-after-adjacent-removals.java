class Solution {
    public String resultingString(String s) {
        Stack<Character>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
            }
            else{
                char ch=st.peek();
                if(ch=='z' && s.charAt(i)=='a' || ch=='a' && s.charAt(i)=='z' || (int)s.charAt(i)==ch+1 || (int)s.charAt(i)==ch-1){
                    st.pop();
                }
                else {
                    st.push(s.charAt(i));
                }
            }
        }
        StringBuilder sb=new StringBuilder("");
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}
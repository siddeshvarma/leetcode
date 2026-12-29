class Solution {
    public String reformat(String s) {
        String temp="";
        String temp1="";
        for(int i=0; i<s.length(); i++) {
            if(Character.isLetter(s.charAt(i))) {
                temp += s.charAt(i);
            }
            else {
                temp1 += s.charAt(i);
            }
        }
        if(Math.abs(temp.length()-temp1.length()) > 1) {
            return "";
        }
        String ans="";
        int j=0;
        int k=0;
        for(int i=0; i<s.length(); i++) {
            if(temp.length() > temp1.length()) {
                if(i%2==0) {
                    ans += temp.charAt(j++);
                }
                else {
                    ans += temp1.charAt(k++);
                }
            }
            else if(temp1.length() > temp.length()) {
                if(i%2==0) {
                    ans += temp1.charAt(k++);
                }
                else {
                    ans += temp.charAt(j++);
                }
            }
            else {
                if(i%2==0) {
                    ans += temp.charAt(j++);
                }
                else {
                    ans += temp1.charAt(k++);
                }
            }
        }
        return ans;
    }
}
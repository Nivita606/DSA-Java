class Solution {
    public String reverseOnlyLetters(String s) {
        int n = s.length();
        StringBuilder sb=new StringBuilder(s);
        int i = 0 ; 
        int j = n-1;
        while(i<j){
            if(!Character.isLetter(sb.charAt(i))) i++;
            else if(!Character.isLetter(sb.charAt(j))) j--;
            else{
                char temp = sb.charAt(i);
                sb.setCharAt(i,sb.charAt(j));
                sb.setCharAt(j,temp);
                i++;
                j--;
            }
        }
        String str=sb.toString();
        return str;
    }
}
class Solution {
    public int lengthOfLastWord(String s) {
        int n = s.length();
        int cnt=0;
        int i = n-1;
        while(i>=0){
            if(s.charAt(i)!=' ') break;
            else i--;
        }
        while(i>=0 && s.charAt(i)!=' '){
            cnt++;
            i--;
        }
        return cnt;
    }
}
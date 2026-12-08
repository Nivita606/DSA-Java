class Solution {
    public char findTheDifference(String s, String t) {
        int xor=0;
        int slen=s.length();
        int tlen=t.length();
        for(int i = 0 ; i < slen ;i++){
            xor^=s.charAt(i);
        }
        for(int i = 0 ; i < tlen ;i++){
            xor^=t.charAt(i);
        }
        return (char) xor;
    }
}
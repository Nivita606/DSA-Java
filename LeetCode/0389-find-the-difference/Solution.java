class Solution {
    public char findTheDifference(String s, String t) {
        HashMap<Character,Integer> map = new HashMap<>();
        int tlen=t.length();
        int slen=s.length();
        char ans=' ';
        for(int i = 0 ; i < slen ; i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i = 0 ; i < tlen ; i++){
            char ch = t.charAt(i);
            if(!map.containsKey(ch) || map.get(ch) == 0){
                ans = ch;
                break;
            }
            map.put(ch, map.get(ch) - 1);
        }
        return ans;
    }
}
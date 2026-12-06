class Solution {
    public boolean digitCount(String num) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0 ; i < num.length() ; i++){
            char ch = num.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int i = 0 ; i < num.length() ; i ++){
            if(map.getOrDefault((char)(i + '0'), 0)!=num.charAt(i)-'0') return false;
        }
        return true;
    }
}
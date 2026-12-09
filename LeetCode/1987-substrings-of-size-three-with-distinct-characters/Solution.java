class Solution {
    public int countGoodSubstrings(String s) {
        int k = 3;
        int cnt=0;
        int n = s.length();
        if(n<3) return 0;
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0 ; i < k ;i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        if(map.size()==3) cnt++;
        for(int i = k ; i< n ;i++){
            map.put(s.charAt(i-k),map.get(s.charAt(i-k))-1);
            if(map.get(s.charAt(i-k))==0) map.remove(s.charAt(i-k));
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            if(map.size()==3) cnt++;
        }
        return cnt;
    }
}
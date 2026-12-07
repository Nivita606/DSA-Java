class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int r = ransomNote.length();
        int m = magazine.length();
        HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();
        for(int i = 0 ; i < r ; i++){
            map1.put(ransomNote.charAt(i),map1.getOrDefault(ransomNote.charAt(i),0)+1);
        }
        for(int i = 0 ; i < m ; i++){
            map2.put(magazine.charAt(i),map2.getOrDefault(magazine.charAt(i),0)+1);
        }
        for(int i = 0 ; i < r ; i++){
            char ch = ransomNote.charAt(i);
            if(!map2.containsKey(ch)|| map1.get(ch)>map2.get(ch)) return false;
        }
        return true;
    }
}
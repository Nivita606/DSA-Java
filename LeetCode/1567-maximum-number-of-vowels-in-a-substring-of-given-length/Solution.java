class Solution {
    public int maxVowels(String s, int k) {
        int ans=0 , cnt=0;
        int n = s.length();
        String vowels = "aeiou";
        for(int i = 0 ; i < k ; i++){
            if(vowels.indexOf(s.charAt(i))!=-1) cnt++;
        }
        ans=cnt;
        for(int i = k ; i < n;i++){
            if(vowels.indexOf(s.charAt(i-k))!=-1) cnt--;
            if(vowels.indexOf(s.charAt(i))!=-1) cnt++;
            ans=Math.max(ans,cnt);
        }
        return ans;
    }
}
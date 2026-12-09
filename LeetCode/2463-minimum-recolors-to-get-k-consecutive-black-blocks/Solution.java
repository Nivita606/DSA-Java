class Solution {
    public int minimumRecolors(String blocks, int k) {
        int ans=0,cnt=0;
        int n=blocks.length();
        for(int i = 0 ; i < k ; i++){
            if(blocks.charAt(i)=='W') cnt++;
        }
        ans=cnt;
        for(int i = k ; i < n ;i++){
            if(blocks.charAt(i-k)=='W') cnt--;
            if(blocks.charAt(i)=='W') cnt++;
            ans=Math.min(ans,cnt);
        }
        return ans;
    }
}
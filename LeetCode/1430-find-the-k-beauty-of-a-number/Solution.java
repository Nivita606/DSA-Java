class Solution {
    public int divisorSubstrings(int num, int k) {
        int cnt=0;
        StringBuilder s = new StringBuilder(String.valueOf(num));
        StringBuilder res=new StringBuilder();
        int n = s.length();
        for(int i = 0 ; i < k ;i++){
            res.append(s.charAt(i));
        }
        int val=Integer.parseInt(res.toString());
        if(val !=0 && num%val==0) cnt++;
        for(int i = k ; i< n ;i++){
            res.deleteCharAt(0);
            res.append(s.charAt(i));
            val=Integer.parseInt(res.toString());
            if(val !=0 && num%val==0) cnt++;
        }
        return cnt;
    }
}
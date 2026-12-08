class Solution {
    public int reverseBits(int n) {
        String res="";
        for(int i = 0; i < 32; i++){
            if(n%2==1) res+="1";
            else res+="0";
            n=n>>>1;
        }
        int p2=1;
        int num=0;
        int len=res.length();
        for(int i = len-1 ; i >=0 ; i--){
            if(res.charAt(i)=='1') num+=p2;
            p2=p2*2;
        }
        return num;
    }
}
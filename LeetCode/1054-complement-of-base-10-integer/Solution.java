class Solution {
    public int bitwiseComplement(int n) {
        int cnt=0;
        if(n==0) return 1;
        String mask="";
        int x = n;
        while(x>0){
            cnt++;
            x/=2;
        }
        for(int i = 0 ; i < cnt ; i++){
            mask+="1";
        }
        int m = Integer.parseInt(mask,2);
        return n^m;
    }
}
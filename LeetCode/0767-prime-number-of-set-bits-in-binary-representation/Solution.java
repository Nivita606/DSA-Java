class Solution {
    public int countPrimeSetBits(int left, int right) {
        int ans=0;
        for(int i = left ; i <= right ; i++){
            int cntB=0;
            int temp=i;
            while(temp>0){
                temp&=(temp-1);
                cntB++;
            }
            int cntF=0;
            for(int j = 1 ; j <= cntB ; j++){
                if(cntB%j==0) cntF++;                
            }
            if(cntF==2) ans++;
        }
        return ans;
    }
}
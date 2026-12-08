class Solution {
    public int[] evenOddBit(int n) {
        int cntB=0,cntE=0,cntO=0;
        int a=n;
        while(n>0){
            n&=(n-1);
            cntB++;
        }
        int m = a&(0x55555555);
        while(m>0){
            m&=(m-1);
            cntE++;
        }
        cntO=cntB-cntE;
        return new int[]{cntE,cntO};
    }
}
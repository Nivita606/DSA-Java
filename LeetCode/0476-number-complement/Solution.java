class Solution {
    public int findComplement(int num) {
        int cnt=0;
        String mask="";
        int x =num;
        while(x>0){
            cnt++;
            x/=2;
        }
        for(int i = 0 ; i < cnt ; i++){
            mask+="1";
        }
        int n = Integer.parseInt(mask,2);
        return num^n;
    }
}
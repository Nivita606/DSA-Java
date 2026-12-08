class Solution {
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int n = nums.size();
        int sum=0;
        for(int i = 0 ; i < n ; i++){
            int cnt=0;
            int temp=i;
            while(temp>0){
                temp&=(temp-1);
                cnt++;
            }
            if(cnt==k) sum+=nums.get(i);
        }
        return sum;
    }
}
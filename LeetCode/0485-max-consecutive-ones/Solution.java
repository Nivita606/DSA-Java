class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxcnt=0;
        int n = nums.length;
        int cnt=0;
        for(int i = 0 ; i < n ; i ++){
            if(nums[i]==1){
                cnt++;
                if(cnt>maxcnt) maxcnt=cnt;
            }
            else cnt=0;
        }
        return maxcnt;
    }
}
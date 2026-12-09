class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum= 0 ;
        int n = nums.length;
        double ans=0.00;
        double avg=0.00;
        for(int i = 0 ; i < k ; i++){
            sum+=nums[i];
        }
        avg=(double)sum/k;
        ans=avg;
        for(int i = k ; i < n ;i++){
            sum=sum-nums[i-k]+nums[i];
            avg=(double)sum/k;
            ans=Math.max(ans,avg);
        }
        return ans;
    }
}
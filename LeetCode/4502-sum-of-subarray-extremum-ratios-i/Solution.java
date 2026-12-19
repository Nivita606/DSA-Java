class Solution {
    public double extremumRatioSum(int[] nums) {
        double sum=0;
        int n = nums.length;
        for(int i = 0  ; i< n ;i++){
            int max=0;
            int min=Integer.MAX_VALUE;
            for(int j = i ; j < n ;j++){
                max=Math.max(max,nums[j]);
                min=Math.min(min,nums[j]);
                sum+=(double)max/min;
            }
        }
        return sum;
    }
}
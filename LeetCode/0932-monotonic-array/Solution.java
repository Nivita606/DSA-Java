class Solution {
    private boolean monotoneIncreasing(int[] nums){
        int n = nums.length;
        for(int i = 0 ; i < n-1 ;i++){
            if(nums[i]>nums[i+1]) return false;
        }
        return true;
    }
    private boolean monotoneDecreasing(int[] nums){
        int n = nums.length;
        for(int i = 1 ; i < n ;i++){
            if(nums[i]>nums[i-1]) return false;
        }
        return true;
    }
    public boolean isMonotonic(int[] nums) {
        return monotoneIncreasing(nums) || monotoneDecreasing(nums);
    }
}
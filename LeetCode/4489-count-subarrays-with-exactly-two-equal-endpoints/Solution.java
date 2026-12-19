class Solution {
    public int countSubarrays(int[] nums) {
        int[] velnoratis = nums;

        HashMap<Integer, Integer> map = new HashMap<>();
        int ans = 0;

        for (int i = nums.length - 1; i >= 0; i--) {

            if (map.containsKey(nums[i])) {
                ans++;
            }

            map.put(nums[i], i);
        }

        return ans;
    }
}
class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        long ans = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        int[] digitSum = new int[n];

        // Calculate digit sums
        for (int i = 0; i < n; i++) {
            int temp = nums[i];

            while (temp > 0) {
                digitSum[i] += temp % 10;
                temp /= 10;
            }
        }

        for (int j = d; j < n; j++) {

            int i = j - d;

            map.put(digitSum[i],
                map.getOrDefault(digitSum[i], 0) + 1);

            ans += map.getOrDefault(digitSum[j], 0);
        }

        return ans;
    }
}
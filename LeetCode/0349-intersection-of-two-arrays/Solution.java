class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int a=nums1.length;
        int[] ans = new int[a];
        int j = 0 ; 
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums1){
            set.add(num);
        }
        for(int i = 0 ; i < nums2.length ; i++){
            if(set.contains(nums2[i])){
                ans[j]=nums2[i];
                j++;
                set.remove(nums2[i]);
            }
        }
        return Arrays.copyOf(ans, j);
    }
}
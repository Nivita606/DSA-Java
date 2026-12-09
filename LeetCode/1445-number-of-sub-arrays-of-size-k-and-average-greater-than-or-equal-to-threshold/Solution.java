class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int ans=0,sum=0,avg=0;
        int n = arr.length;
        for(int i = 0 ; i < k ; i++){
            sum+=arr[i];
        }
        avg=sum/k;
        if(avg>=threshold) ans++;
        for(int i = k ; i < n ; i++){
            sum=sum-arr[i-k]+arr[i];
            avg=sum/k;
            if(avg>=threshold) ans++;
        }
        return ans;
    }
}
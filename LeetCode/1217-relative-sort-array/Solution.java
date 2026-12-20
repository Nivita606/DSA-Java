class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int n=arr1.length;
        int cnt=0;
        int m=arr2.length;
        int[] ans=new int[n];
        int[] remaining = new int[n];
        int k = 0;
        for(int i = 0; i<m;i++){
            for(int j = 0 ; j < n ;j++){
                if(arr1[j]==arr2[i]){
                    ans[cnt]=arr1[j];
                    cnt++;
                }
            }
        }
        for(int j = 0; j < n; j++) {
            boolean found = false;

            for(int i = 0; i < m; i++) {
                if(arr1[j] == arr2[i]) {
                    found = true;
                    break;
                }
            }

            if(!found) {
                remaining[k] = arr1[j];
                k++;
            }
        }

        // Sort the remaining elements
        Arrays.sort(remaining, 0, k);

        // Append them to ans
        for(int i = 0; i < k; i++) {
            ans[cnt] = remaining[i];
            cnt++;
        }
        return ans;
    }
}
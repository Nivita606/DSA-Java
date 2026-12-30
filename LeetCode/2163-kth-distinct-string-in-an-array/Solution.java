class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        String ans="";
        int cnt=0;
        int n = arr.length;
        for(int i = 0 ; i < n ; i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(int i = 0 ; i < n ; i++){
            if(map.get(arr[i])==1){
                cnt++;
                if(cnt==k){
                    ans+=arr[i];
                    break;
                }
            }
        }
        return ans;
    }
}
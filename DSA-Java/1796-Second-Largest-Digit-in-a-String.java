class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0 ; i < n ; i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                set.add(ch-'0');
            }
        }
        Integer[] arr = set.toArray(new Integer[0]);
        int t = arr.length;
        if(t<=1) return -1;
        int slar=Integer.MIN_VALUE;
        int lar=arr[0];
        for(int i = 1 ; i < t ; i++){
            if(arr[i]>lar){
                slar=lar;
                lar=arr[i];
            }
            else if(arr[i]<lar && arr[i]>slar){
                slar=arr[i];
            }
        }
        return slar;
    }
}
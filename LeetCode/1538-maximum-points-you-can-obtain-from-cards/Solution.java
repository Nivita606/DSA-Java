class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int lsum=0,rsum=0,msum=0;
        int n = cardPoints.length;
        for(int i = 0 ; i < k ;i++){
            lsum+=cardPoints[i];
            msum=lsum;
        }
        int rInd=n-1;
        for(int i = k-1 ; i>=0 ;i--){
            lsum-=cardPoints[i];
            rsum+=cardPoints[rInd];
            rInd--;
            msum=Math.max(msum,lsum+rsum);
        }
        return msum;
    }
}
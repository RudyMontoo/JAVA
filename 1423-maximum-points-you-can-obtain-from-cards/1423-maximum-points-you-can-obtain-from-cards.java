class Solution {
    public int maxScore(int[] cardPoints, int k) {
        //ude brute force of sliding window (nested)
        // so lets do it by two pointer
        int n=cardPoints.length;
       
        int lsum=0;
        int rsum=0;
        int ans=0;
        for(int i=0;i<k;i++){
            lsum+=cardPoints[i];
        }
        ans=lsum;
        int l=k-1;
        int r=n-1;
        
        while(l>=0){
            lsum-=cardPoints[l];
            l--;
            rsum+=cardPoints[r];
            r--;
            ans=Math.max(ans,lsum+rsum);
        }
        return ans;
    
    }
}
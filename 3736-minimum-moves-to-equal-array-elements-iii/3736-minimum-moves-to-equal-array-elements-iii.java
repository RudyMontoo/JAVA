class Solution {
    public int minMoves(int[] nums) {
        int max=0;
        for(var x: nums){
            max=Math.max(max,x);
        }
        int ans=0;
        for(var x:nums){
            ans+=(max-x);
        }
        return ans;
    }
}
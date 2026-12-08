class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2!=0){
                nums[i]=1;
            }
            else nums[i]=0;
        }

        // now we cnvt this problem into binary count problme which we have done previously
        // https://leetcode.com/problems/binary-subarrays-with-sum/
        return func(nums,k)-func(nums,k-1);
    }
     public int func(int[] nums, int goal){
        int n=nums.length;
        int cnt=0;
        int l=0;
        int r=0;
        int sum=0;
        if(goal<0)return 0;
        while(r<n){
            sum+=nums[r];
            while(sum>goal){
                sum=sum-nums[l];
                l++;
            }
            cnt=cnt+(r-l+1);
            r++;
        }
        return cnt;
    }
}
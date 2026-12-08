class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        // method 1 nested loop
        int n=nums.length;
        int cnt=0;
        // METHOD 1 BRUTE FORCE 
        // for(int i=0;i<n;i++){
        //     int sum=0;
        //     for(int j=i;j<n;j++){
        //         sum+=nums[j];
        //         if(sum==goal)cnt++;
        //         if (sum > goal) 
        //         {
        //             break; // Optimization since all elements are non-negative
        //         }
        //     }
        // }

        // METHOD 2 TWO POINTER
        // NOTE-> no of subarray where sum<=goal
        return func(nums,goal)-func(nums,goal-1);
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
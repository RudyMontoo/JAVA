class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        int[] ans=new int[n];
        for(int i = 0; i < n; i++) {
            int j = (i + 1) % n;
            boolean found = false;

            while(j != i) {
                if(nums[j] > nums[i]) {
                    ans[i]=nums[j];
                    found = true;
                    break;
                }

                j = (j + 1) % n;
            }

            if(!found) {
                ans[i]=-1;
            }
        }
        
        
        return ans;
    }
}
class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int l=0;
        int r=0;
        int len=0;
        // use queue for storing idx where u done changes
        Queue<Integer> q=new LinkedList<>();
        while(r<n){
            if(nums[r]==0){
                    q.add(r);
            }
            if(q.size()>k){
                    l=q.poll()+1;
                }
            len=Math.max(len, r-l+1);
            r++;
        }
        return len;
    }
}
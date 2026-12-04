class Solution {
    public int longestOnes(int[] nums, int k) {
        // // method 1 using queue
        int n=nums.length;
        int l=0;
        int len=0;
        // // use queue for storing idx where u done changes
        // Queue<Integer> q=new LinkedList<>();
        // while(r<n){
        //     if(nums[r]==0){
        //             q.add(r);
        //     }
        //     if(q.size()>k){
        //             l=q.poll()+1;
        //         }
        //     len=Math.max(len, r-l+1);
        //     r++;
        // }
        // return len;4



        // method 2 using count like we only need to count zeroes
    int zeros = 0;
    for (int r = 0; r < n; r++) {
        if (nums[r] == 0) zeros++;
        while (zeros > k) {
            if (nums[l] == 0) zeros--;
            l++;
        }
        len = Math.max(len, r - l + 1);
    }
    return len;
    }
}
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        Deque<Integer> st=new ArrayDeque<>();  //storing index iin it
        int[] ans=new int[n-k+1];
        int idx=0;
        for(int i=0;i<n;i++){
            // window
            while(!st.isEmpty() && st.peekFirst()<=i-k){
                st.pollFirst();
            }
            // if we get max then we have in window
            while(!st.isEmpty() && nums[st.peekLast()]<=nums[i]){
                st.pollLast();
            }

            st.offerLast(i);
            // 4. window is full, so the front is the answer
            if (i >= k - 1) {
                ans[i - k + 1] = nums[st.peekFirst()];
            }
        }
        return ans;
    }
}
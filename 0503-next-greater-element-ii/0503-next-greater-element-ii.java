class Solution {
    public int[] nextGreaterElements(int[] nums) {
        // METHOD 1 BRUTE FORCE
        // int n=nums.length;
        // int[] ans=new int[n];
        // for(int i = 0; i < n; i++) {
        //     int j = (i + 1) % n;
        //     boolean found = false;

        //     while(j != i) {
        //         if(nums[j] > nums[i]) {
        //             ans[i]=nums[j];
        //             found = true;
        //             break;
        //         }

        //         j = (j + 1) % n;
        //     }

        //     if(!found) {
        //         ans[i]=-1;
        //     }
        // }
        
        
        // return ans;

        // METHOD 2 STACK AND HYPOTHETICAL APPROCH

        int n=nums.length;
        Stack<Integer> st=new Stack<>();
        int[] ans=new int[n];
        for(int i=2*n-1;i>=0;i--){
            while(!st.empty() && st.peek()<=nums[i%n]){
                st.pop();
            }
            if(i<n){
                if(st.empty())ans[i]=-1;
                else ans[i]=st.peek();
            }
            st.push(nums[i%n]);
        }
        return ans;
    }
}
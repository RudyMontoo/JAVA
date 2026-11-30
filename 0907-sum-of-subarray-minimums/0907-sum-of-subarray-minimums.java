class Solution {
    public int sumSubarrayMins(int[] arr) {
        // METHOD 1 BRUTE FORCE APPROACH 
        // int mod = 1_000_000_007;
        // int n= arr.length;
        // long sum=0;

        // for(int i=0;i<n;i++){
        //     int min=Integer.MAX_VALUE;
        //     for(int j=i;j<n;j++){
        //         min=Math.min(arr[j],min);
        //         sum=(sum+min)%mod;
        //     }
        // }
        // return (int)sum;



        // Method 2 Optimize code
        int mod = 1_000_000_007;
        int n= arr.length;
        long sum=0;
        int[] pse=findPSE(arr);
        int[] nse=findNSE(arr);
        for (int i = 0; i < n; i++) {
            long left = i - pse[i];
            long right = nse[i] - i;

            long contribution = (arr[i] * left % mod) * right % mod;
            sum = (sum + contribution) % mod;
        }

        return (int)sum;
    }

   static int[] findPSE(int[] arr) {
    int n = arr.length;
    int[] pse = new int[n];
    Stack<Integer> st = new Stack<>();

    for (int i = 0; i < n; i++) {
        while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
            st.pop();
        }

        pse[i] = st.isEmpty() ? -1 : st.peek();
        st.push(i);
    }

    return pse;
}
static int[] findNSE(int[] arr) {
    int n = arr.length;
    int[] nse = new int[n];
    Stack<Integer> st = new Stack<>();

    for (int i = n - 1; i >= 0; i--) {
        while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
            st.pop();
        }

        nse[i] = st.isEmpty() ? n : st.peek();
        st.push(i);
    }

    return nse;
}
}
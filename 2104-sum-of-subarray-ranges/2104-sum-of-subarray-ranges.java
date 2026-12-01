class Solution {
    public long subArrayRanges(int[] arr) {
        //  int mod = 1_000_000_007;
        int n= arr.length;
        // sum1-> minimum sum
        // sum2 -> maximum sum
        long sum1=0;
        int[] pse=findPSE(arr);
        int[] nse=findNSE(arr);
        for (int i = 0; i < n; i++) {
            long left = i - pse[i];
            long right = nse[i] - i;

            long contribution = (arr[i] * left ) * right;
            sum1 = (sum1 + contribution);
        }

        long sum2=0;
        int[] pge=findPGE(arr);
        int[] nge=findNGE(arr);
        for (int i = 0; i < n; i++) {
            long left = i - pge[i];
            long right = nge[i] - i;

            long contribution = (arr[i] * left) * right ;
            sum2 = (sum2 + contribution) ;
        }


        return sum2-sum1;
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
static int[] findPGE(int[] arr) {
    int n = arr.length;
    int[] pge = new int[n];
    Stack<Integer> st = new Stack<>();

    for (int i = 0; i < n; i++) {
        while (!st.isEmpty() && arr[st.peek()] < arr[i]) {
            st.pop();
        }

        pge[i] = st.isEmpty() ? -1 : st.peek();
        st.push(i);
    }

    return pge;
}

static int[] findNGE(int[] arr){
    int n = arr.length;
    int[] nge = new int[n];
    Stack<Integer> st = new Stack<>();

    for (int i = n - 1; i >= 0; i--) {
        while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
            st.pop();
        }

        nge[i] = st.isEmpty() ? n : st.peek();
        st.push(i);
    }

    return nge;
}
}
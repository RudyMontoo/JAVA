class Solution {
    public String removeKdigits(String num, int k) {
        int n=num.length();
        if(k>=n)return "0";
        Stack<Integer> st=new Stack<Integer>();
        for(int i=0;i<n;i++){
            char x=num.charAt(i);
            while(!st.isEmpty() && st.peek()>x-'0' && k>0){
                st.pop();
                k--;
            }
            st.push(x-'0');

        }

        while (k > 0) {
            st.pop();
            k--;
        }

        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            char x = (char) (st.peek() + '0');
            st.pop();
            sb.append(x);
        }
        sb.reverse();

        int i = 0;
        while (i < sb.length() && sb.charAt(i) == '0') {
            i++;
        }

        String ans = sb.substring(i);

        // Step 5: Handle empty result
        return ans.isEmpty() ? "0" : ans;
    }
}
class X {
    int val;
    int min;   // minimum of the stack from the bottom up to this element

    public X(int val, int min) {
        this.val = val;
        this.min = min;
    }
}

class MinStack {
    private final Deque<X> st = new ArrayDeque<>();

    public MinStack() {}

    public void push(int val) {
        int curMin = st.isEmpty() ? val : Math.min(val, st.peek().min);
        st.push(new X(val, curMin));
    }

    public void pop() {
        st.pop();
    }

    public int top() {
        return st.peek().val;
    }

    public int getMin() {
        return st.peek().min;
    }
}
/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */
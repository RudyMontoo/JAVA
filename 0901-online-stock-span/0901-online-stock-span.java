class StockSpanner {
       List<Integer> prices = new ArrayList<>();
    List<Integer> spans = new ArrayList<>();

    public int next(int price) {
        int span = 1;
        int j = prices.size() - 1;

        while (j >= 0 && prices.get(j) <= price) {
            span += spans.get(j);
            j -= spans.get(j);   // jump over the whole block
        }

        prices.add(price);
        spans.add(span);
        return span;
    }

}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */
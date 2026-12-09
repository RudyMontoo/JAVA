class heap{
    int idx;
    int val;
    public heap(int idx, int val){
        this.idx=idx;
        this.val=val;
    }
}
class Solution {
    public int findKthLargest(int[] nums, int k) {
        // PriorityQueue<heap> pq=new PriorityQueue<>((a,b)->a.val-b.val);
        // for(int i=0;i<nums.length;i++){
        //     pq.add(new heap(i,nums[i]));
        //      if(pq.size()>k){
        //       pq.poll();
        // }
        // }

        PriorityQueue<Integer> pq =
    new PriorityQueue<>(Collections.reverseOrder());

for (int x : nums) {
    pq.add(x);
}

for (int i = 1; i < k; i++) {
    pq.poll();
}

return pq.peek();


       
        // return pq.peek().val;
    }
}
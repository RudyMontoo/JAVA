class Solution {
    List<List<Integer>> result=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> list=new ArrayList<>();
        func(0,nums,list);
        return result;
    }

    public void func(int idx, int[] nums, List<Integer> list){
        if(idx==nums.length){
            result.add(new ArrayList<>(list));
            return;
        }
        // take
        list.add(nums[idx]);
        func(idx+1,nums,list);
        list.remove(list.size()-1);
        // not take;
        func(idx+1,nums,list);
        return;
    }
}
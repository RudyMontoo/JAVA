import java.util.HashMap;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        // 1. store nums values -> their index
        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        // 2. iterate over operations
        for (int i = 0; i < m; i++) {
            int oldVal = operations[i][0];
            int newVal = operations[i][1];

            int idx = map.get(oldVal);   
            nums[idx] = newVal;          
            map.remove(oldVal);          
            map.put(newVal, idx);        
        }

        return nums;
    }
}
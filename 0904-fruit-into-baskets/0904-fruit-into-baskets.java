class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> map=new HashMap<>();  // fruits and its frequency
        int n=fruits.length;
        int l=0;
        int len=0;
        for(int r=0;r<n;r++){
            map.put(fruits[r], map.getOrDefault(fruits[r],0)+1);
            while(map.size()>2){
                map.put(fruits[l], map.getOrDefault(fruits[l],0)-1);
                if (map.get(fruits[l]) == 0) {
                    map.remove(fruits[l]);
                }
               l++;
            }
            len=Math.max(len,r-l+1);
        }
        return len;
    }
}
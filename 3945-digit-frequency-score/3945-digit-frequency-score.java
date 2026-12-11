class Solution {
    public int digitFrequencyScore(int n) {
        HashMap<Integer,Integer> map=new HashMap<>();
        while(n>0){
            int a=n%10;
            map.put(a,map.getOrDefault(a,0)+1);
            n=n/10;
        }

        int sum=0;
        for(var x: map.keySet()){
            sum+=x*map.get(x);
        }
        return sum;
    }
}
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int len=0;
        int l=0;
        int r=0;
        HashMap<Character, Integer> map=new HashMap<>();
        while(r<n){
           
                // since we get the duplicate 
                // first store len 
                if(map.containsKey(s.charAt(r))){
                    l = Math.max(l, map.get(s.charAt(r)) + 1);
                }
                map.put(s.charAt(r),r);
                len=Math.max(len,r-l+1);
            
            r++;
        }
    return len;
    }
}
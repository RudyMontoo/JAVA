class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int l=0;
        int r=0;
        int maxLen=0;
        int maxf=0;
        int[] hash=new int[26];
        while(r<n){
            char x=s.charAt(r);
            hash[x-'A']++;
            maxf=Math.max(maxf,hash[x-'A']);
            while((r-l+1)-maxf>k){
                hash[s.charAt(l)-'A']--;
                maxf=0;
                for(var ch:hash){
                    maxf=Math.max(maxf,ch);
                }
                l++;
            }
            if((r-l+1)-maxf<=k){
                maxLen=Math.max(maxLen,r-l+1);
            }
            r++;
        }
        return maxLen;
    }
}
//METHOD 1 FREQUENCY MAP APPROACH
// class Solution {
//     public String minWindow(String s, String t) {
//         int n=s.length();
//         int m=t.length();
//         if(n<m)return "";
//         int minLen=Integer.MAX_VALUE;
//         int start=0;
//         for(int i=0;i<n;i++){
//              int[] hash=new int[256];
//              for(int j=0;j<m;j++){
//                 int x=t.charAt(j);
//                 hash[x-'A']++;
//              }
//              int cnt=0;
//              for(int j=i;j<n;j++){
//                 int x=s.charAt(j);
//                 if(hash[x-'A']>0){
//                     cnt++;
//                 }
//                 hash[x-'A']--;
//                 if(cnt==m){
//                     if(j-i+1<minLen){
//                         minLen=j-i+1;
//                         start=i;
//                         break;
//                     }
//                 }
//              }
//         }
//         return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);

//     }
// }



// METHOD 2-> WINDOW SLIDING TECHNIQUE
class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n < m) return "";

        int[] hash = new int[256];
        for (int j = 0; j < m; j++) {
            hash[t.charAt(j)]++;            // how many of each char we need
        }

        int minLen = Integer.MAX_VALUE;
        int start = 0;
        int l = 0;
        int r = 0;
        int cnt = 0;                        // how many chars of t are matched

        while (r < n) {
            char x = s.charAt(r);
            if (hash[x] > 0) {
                cnt++;                      // this char was really needed
            }
            hash[x]--;                      // can go negative for extras

            while (cnt == m) {              // window is valid, shrink from left
                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    start = l;
                }

                char left = s.charAt(l);
                hash[left]++;               // give it back
                if (hash[left] > 0) {
                    cnt--;                  // now something is missing again
                }
                l++;
            }

            r++;
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}
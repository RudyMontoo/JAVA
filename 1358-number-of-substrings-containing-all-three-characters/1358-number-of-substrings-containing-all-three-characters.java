class Solution {
    public int numberOfSubstrings(String s) {
        int n=s.length();
        int cnt=0;
        // method 1 nested loop
        // for(int i=0;i<n-2;i++){
        //     int[] hash=new int[3];
        //     for(int j=i;j<n;j++){
        //         char x=s.charAt(j);
        //         hash[x-'a']++;
        //         if(hash[0]>0 && hash[1]>0 && hash[2]>0){
        //             // valid found
        //             cnt=cnt+1+(n-j-1);
        //             break;
        //         }
        //     }
        // }


        // method 2 two pointer 
        int l=0;
        int[] hash=new int[3];
        Arrays.fill(hash,-1);
        for(int r=0;r<n;r++){
            char x=s.charAt(r);
            hash[x-'a']=r;
            if(hash[0]>=0 && hash[1]>=0 && hash[2]>=0){
                // valid;
                int min=Math.min(hash[0], Math.min(hash[1], hash[2]));
                cnt+=min+1;
            }
        }

        return cnt;
    }
}
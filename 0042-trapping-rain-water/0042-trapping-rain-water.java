class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int total=0;
        int[] prefixMax=pM(height);
        int[] suffixMax=sM(height);
        for(int i=0;i<n;i++){
           if(height[i]<prefixMax[i] && height[i]<suffixMax[i]){
            total+=Math.min(prefixMax[i], suffixMax[i])-height[i];
           }
        }
        return total;
    }

    public int[] pM(int[] height){
        int n=height.length;
        int[] prefixMax=new int[n];
        int h=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            h=Math.max(h,height[i]);
            prefixMax[i]=h;
        }
        return prefixMax;
    }

    public int[] sM(int[] height){
        int n=height.length;
        int[] suffixMax=new int[n];
        int h=Integer.MIN_VALUE;
        for(int i=n-1;i>=0;i--){
            h=Math.max(h,height[i]);
            suffixMax[i]=h;
        }
        return suffixMax;
    }
}
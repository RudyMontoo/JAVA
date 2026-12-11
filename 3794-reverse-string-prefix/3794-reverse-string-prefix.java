class Solution {
    public String reversePrefix(String s, int k) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
            sb.append(ch);
        }
        sb.reverse();
        sb.append(s.substring(k));
return sb.toString();
    }
}
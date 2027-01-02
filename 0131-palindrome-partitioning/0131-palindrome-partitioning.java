class Solution {
    final List<List<String>> result=new ArrayList<>();
    public List<List<String>> partition(String s){
        func(0,s,new ArrayList<>());
        return result;
    }
    public void func(int start, String s, List<String> list){
        if(start==s.length()){
            result.add(new ArrayList<>(list));
            return;
        }
        for(int end = start; end < s.length(); end++) {

        if(isPalin(start, end, s)){

        list.add(s.substring(start, end+1));

        func(end+1, s, list);

        list.remove(list.size() - 1);
        }
        }
        return;
    }


   public  boolean isPalin(int i, int j, String s) {
    
    if (i >= j) {
        return true;
    }

    // Mismatch
    if (s.charAt(i) != s.charAt(j)) {
        return false;
    }

    // Move both pointers inward
    return isPalin(i + 1, j - 1, s);
}
}

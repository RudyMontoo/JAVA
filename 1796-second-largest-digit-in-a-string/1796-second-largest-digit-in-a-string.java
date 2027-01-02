class Solution {
    public int secondHighest(String s) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - '0';
            if (ch >= 0 && ch <= 9 && !list.contains(ch)) {
                list.add(ch);
            }
        }
        Collections.sort(list);
        return list.size() < 2 ? -1 : list.get(list.size() - 2);
    }
}
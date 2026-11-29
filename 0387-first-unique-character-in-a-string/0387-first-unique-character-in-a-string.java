class Solution {
    public int firstUniqChar(String s) {
        int n = s.length();
        List<Character> l = new ArrayList<>();
        Set<Character> set = new HashSet<>();
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(set.contains(ch)){
                l.remove(Character.valueOf(ch));
            }
            else{
                l.add(ch);
                set.add(ch);
            }
        }
        if(l.isEmpty()){
            return -1;
        }
        return s.indexOf(l.get(0));
    }
}
class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> temp = new ArrayList<>();

        backtrack(ans, temp, s, 0);
        return ans;
    }

    public void backtrack(List<List<String>> ans, List<String> temp, String s, int start) {
        if (start == s.length()) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = start; i < s.length(); i++) {
            String part = s.substring(start, i + 1);

            if (isp(part)) {
                temp.add(part);
                backtrack(ans, temp, s, i + 1);
                temp.remove(temp.size() - 1);
            }
        }
    }

    public boolean isp(String temp) {
        int l = 0;
        int r = temp.length() - 1;

        while (l < r) {
            char ch1 = temp.charAt(l);
            char ch2 = temp.charAt(r);

            if (ch1 != ch2) {
                return false;
            }

            r--;
            l++;
        }

        return true;
    }
}
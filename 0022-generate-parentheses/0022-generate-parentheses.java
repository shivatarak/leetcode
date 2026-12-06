class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        String temp = "";
        backtrack(ans, temp, n, 0, 0);
        return ans;
    }
    public void backtrack(List<String> ans, String temp,int n, int open, int close) {
        if (open == n && close == n) {
            ans.add(temp);
            return;
        }
        if (open < n) {
            temp = temp + '(';
            open++;
            backtrack(ans, temp, n, open, close);
            temp = temp.substring(0, temp.length() - 1);
            open--;
        }
        if (close < open) {
            temp = temp + ')';
            close++;
            backtrack(ans, temp, n, open, close);
            temp = temp.substring(0, temp.length() - 1);
            close--;
        }
    }
}
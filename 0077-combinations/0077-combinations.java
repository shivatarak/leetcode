
class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(ans, new ArrayList<>(), n, k, 0);
        return ans;
    }
    public void backtrack(List<List<Integer>> ans,List<Integer> temp,int n, int k, int t) {
        if (temp.size() == k) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        for (int i = t; i < n; i++) {
            temp.add(i + 1);
            backtrack(ans, temp, n, k, i + 1);
            temp.remove(temp.size() - 1);
        }
    }
}

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Set<List<Integer>> ans = new HashSet<>();
        Arrays.sort(candidates);
        int sum = 0;
        backtrack(ans, new ArrayList<>(), candidates, target, sum, 0);
        return new ArrayList<>(ans);
    }
    public void backtrack(Set<List<Integer>> ans,List<Integer> temp,int[] candidates,int target,int sum,int start){
        if (sum == target) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        if (sum > target) {
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }
            temp.add(candidates[i]);
            sum += candidates[i];
            backtrack(ans, temp, candidates, target, sum, i + 1);
            temp.remove(temp.size() - 1);
            sum -= candidates[i];
        }
    }
}
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>>ans=new ArrayList<>();
        int sum=0;
        backtrack(ans,new ArrayList<>(),candidates,target,sum,0);
        return ans;
    }
    public void backtrack(List<List<Integer>> ans,List<Integer> temp,int[] candidates,int target,int sum,int start){
        if(sum==target){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(sum>target){
            return;
        }
        for(int i=start;i<candidates.length;i++){
            temp.add(candidates[i]);
            sum+=candidates[i];
            backtrack(ans,temp,candidates,target,sum,i);
            temp.remove(temp.size()-1);
            sum-=candidates[i];
        }
    }
}
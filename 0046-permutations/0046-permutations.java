class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        int n=0;
        backtrack(ans,new ArrayList<>(),nums,n);
        return ans;
    }
    public void backtrack(List<List<Integer>> ans,List<Integer> temp,int[] nums,int n){
        if(n==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(n>nums.length){
            return;
        }
        for(int i=0;i<nums.length;i++){
            if (temp.contains(nums[i])) {
                continue;
            }
            temp.add(nums[i]);
            n++;
            backtrack(ans,temp,nums,n);
            temp.remove(temp.size()-1);
            n--;
        }
    } 
}
class Solution {
    public List<String> generateParenthesis(int n) {
        List<String>ans=new ArrayList<>();
        String temp="";
        backtrack(ans,temp,n,0,0);
        return ans;
    }
    public void backtrack(List<String> ans,String temp,int n,int o,int c){
        if(o==n && c==n){
            ans.add(temp);
            return;
        }
        if(o<n){
            backtrack(ans,temp+'(',n,o+1,c);
        }
        if(c<o){
            backtrack(ans,temp+')',n,o,c+1);
        }
    }
}
class Solution {
    public List<String> letterCombinations(String digits) {
    String[] map = {
        "",     
        "",     
        "abc",  // 2
        "def",  // 3
        "ghi",  // 4
        "jkl",  // 5
        "mno",  // 6
        "pqrs", // 7
        "tuv",  // 8
        "wxyz"  // 9
        };
        List<String> ans=new ArrayList<>();
        String temp="";
        backtrack(ans,temp,map,digits,0);
        return ans; 
    }
    public void backtrack(List<String>ans,String temp,String[] map,String digits,int n){
        if(n==digits.length()){
            ans.add(temp);
            return;
        }
        if(n>digits.length()){
            return;
        }
        char ch=digits.charAt(n);
        String s=map[ch-'0'];
        for(int i=0;i<s.length();i++){
            char ch1=s.charAt(i);
            temp=temp+ch1;
            backtrack(ans,temp,map,digits,n+1);
            temp = temp.substring(0, temp.length() - 1);
        }
    }
}
class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int max=-1;
        int k=-1;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isLetter(ch)){
                continue;
            }
            else{
                int m=ch-'0';
                if (m > max) {
                    k = max;
                    max = m;
                }
                else if (m < max && m > k) {
                    k = m;
                }
            }
        }
        return k;
    }
}
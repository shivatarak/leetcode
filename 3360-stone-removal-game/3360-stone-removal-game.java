class Solution {
    public boolean canAliceWin(int n) {
        int c=10;
        int k=0;
        while(n>=c){
            n=n-c;
            k++;
            c--;
        }
        if(k%2!=0){
            return true;
        }
        return false;
    }
}
class Solution {
    public boolean canAliceWin(int n) {
        return can(n,10);
    }
    public boolean can(int n,int k){
        if(k>n){
            return false;
        }
        return !can(n-k,k-1);
    }
}
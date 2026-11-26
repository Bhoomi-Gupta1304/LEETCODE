class Solution {
    public boolean canAliceWin(int n) {
        return can(n,10);
    }
    public boolean can(int n,int k){
        if(k==0 && n!=0){
            return false;
        }
        if(k>n && k%2==0){
            return false;
        }
        if(k>n && k%2!=0){
            return true;
        }
        return can(n-k,k-1);
    }
}
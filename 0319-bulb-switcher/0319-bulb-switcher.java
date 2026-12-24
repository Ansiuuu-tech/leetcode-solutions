class Solution {
    public int bulbSwitch(int n) {
        if(n==1)
        return 1;
        int ans=(int)Math.floor(Math.sqrt(n));
        return ans;
    }
}
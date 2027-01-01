class Solution {
    public boolean judgeSquareSum(int c) {
        for(long i = 0; i * i <= c; i++){
            double ans = Math.sqrt(c - i*i);
            if(ans == (int)ans){
                return true;
            }
        }
        return false;
    }
}
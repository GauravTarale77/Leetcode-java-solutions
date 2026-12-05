class Solution {
    public int binaryGap(int n) {
        int ans = 0, x = 0, t = 0;

        while(n > 0){
            if((n & 1) == 1){
                if(t == 1){
                    ans = Math.max(ans, x);
                }
                x = 1;
                t = 1;
            }else{
                x++;
            }
            n >>= 1;
        }
        return ans;
    }
}
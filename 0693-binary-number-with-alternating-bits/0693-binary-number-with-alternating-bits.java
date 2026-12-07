class Solution {
    public boolean hasAlternatingBits(int n) {
        int once = 0, zero = 0;
        while(n > 0){
            if((n & 1) == 1 && once == 1){
                return false;
            }else if((n & 1) == 1){
                once = 1;
                zero = 0;
            }else if((n & 1) != 1 && zero == 1){
                return false;
            }else{
                zero = 1;
                once = 0;
            }
            n >>= 1;
        }
        return true;
    }
}
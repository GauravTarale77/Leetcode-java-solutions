class Solution {
    public int countPrimeSetBits(int left, int right) {
        int ans = 0;
        for(int i = left; i <= right; i++){
            if(isPrime(i)){
                ans++;
            }
        }
        return ans;
    }
    private boolean isPrime(int n){
        int count = 0;
        while(n > 0){
            if((n & 1) == 1){
                count++;
            }
            n >>= 1;
        }
        if(count < 2){
            return false;
        }
        for(int i = 2; i <= count/2; i++){
            if(count % i == 0){
                return false;
            }
        }
        return true;
    }
}
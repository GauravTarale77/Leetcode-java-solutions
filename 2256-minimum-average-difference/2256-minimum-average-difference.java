class Solution {
    public int minimumAverageDifference(int[] nums) {
        int ans = 0;
        long total = 0;
        long max = Long.MAX_VALUE, left = 0;
        int n = nums.length;

        for(int num : nums){
            total += num;
        }
        for(int i = 0; i < n; i++){
            left += nums[i];
            long diff = Math.abs(left/(i+1) - (total-left)/Math.max(n-i-1, 1));
            if(diff < max){
                max = diff;
                ans = i;
            }
        }
        return ans;
    }
}
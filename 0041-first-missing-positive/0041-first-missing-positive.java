class Solution {
    public int firstMissingPositive(int[] nums) {
        Arrays.sort(nums);
        int ans = 1;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 1){
                i++;
                ans++;
                while(i < nums.length){
                    if(nums[i] == ans){
                        ans++;
                    }
                    i++;  
                }
            }
        }
        return ans;
    }
}
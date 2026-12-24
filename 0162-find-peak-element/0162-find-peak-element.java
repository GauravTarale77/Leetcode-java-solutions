class Solution {
    public int findPeakElement(int[] nums) {
        int[] dup = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            dup[i] = nums[i];
        }
        Arrays.sort(dup);
        int max = dup[dup.length-1];

        for(int i = 0; i < nums.length; i++){
            if(nums[i] == max){
                return i;
            }
        }
        return 0;
    }
}
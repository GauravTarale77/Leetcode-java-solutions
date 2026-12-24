class Solution {
    public int findPeakElement(int[] nums) {
        // int[] dup = new int[nums.length];
        // for(int i = 0; i < nums.length; i++){
        //     dup[i] = nums[i];
        // }
        // Arrays.sort(dup);
        // int max = dup[dup.length-1];

        // for(int i = 0; i < nums.length; i++){
        //     if(nums[i] == max){
        //         return i;
        //     }
        // }
        // return 0;
        
        int left = 0;
        int right = nums.length - 1;
        while(left < right) {
            int mid = left + (right-left) / 2;
            if(nums[mid] < nums[mid+1]) {
                left = mid + 1;
            }
            else if(nums[mid] > nums[mid+1]) {
                right = mid;
            }
        }
        return left;
    }
}
class Solution {
    public List<Boolean> prefixesDivBy5(int[] nums) {
        ArrayList<Boolean> ans = new ArrayList<>();
        int temp = 0;

        for(int i = 0; i < nums.length; i++){
            temp = (temp * 2 + nums[i]) % 5;
            ans.add(temp == 0);
        }
        return ans;
    }
}
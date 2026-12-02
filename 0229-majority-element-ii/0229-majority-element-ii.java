class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        for(int i = 0; i < n; i++){
            if(map.get(nums[i]) > n / 3){
                ans.add(nums[i]);
                map.put(nums[i], map.getOrDefault(nums[i], 0) - n);
            }
        }
        return ans;
    }
}
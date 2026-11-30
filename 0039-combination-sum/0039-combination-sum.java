class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        makeCombination(candidates, target, 0, new ArrayList<>(), 0, ans);
        return ans;
    }
    public void makeCombination(int[] candidates, int target, int idx, ArrayList<Integer> temp, int total, List<List<Integer>> ans){
        if(total == target){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(total > target || idx >= candidates.length){
            return;
        }
        temp.add(candidates[idx]);
        makeCombination(candidates, target, idx, temp, total + candidates[idx], ans);
        temp.remove(temp.size()-1);
        makeCombination(candidates, target, idx + 1, temp, total, ans);
    }
}
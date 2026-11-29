class Solution {
    public int climbStairs(int n, int[] costs) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return climbing(n, costs, dp);
    }
    private int climbing(int n, int[] costs, int[] dp){
        if(n == 0){
            return 0;
        }
        if(dp[n] != -1){
            return dp[n];
        }
        int oneStep = climbing(n-1, costs, dp) + Math.abs(costs[n - 1] + 1);

        int twoStep = Integer.MAX_VALUE;
        if(n > 1){
            twoStep = climbing(n-2, costs, dp) + Math.abs(costs[n - 1] + 4);
        }
        int threeStep = Integer.MAX_VALUE;
        if(n > 2){
            threeStep = climbing(n-3, costs, dp) + Math.abs(costs[n - 1] + 9);
        }
        
        return dp[n] = Math.min(oneStep, Math.min(twoStep, threeStep));
    }
}
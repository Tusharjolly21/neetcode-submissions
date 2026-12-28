class Solution {
    private int[][] memo;
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        memo = new int[n][n + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return dfs(nums,0, -1);
    }
    private int dfs(int[] nums, int idx, int prevIdx){
        if(idx == nums.length){
            return 0;
        }
        if(memo[idx][prevIdx+1]!=-1){
            return memo[idx][prevIdx+1];
        }
        int skip = dfs(nums,idx+1,prevIdx);

        int take = 0;

        if(prevIdx==-1 || nums[idx]>nums[prevIdx]){
            take = 1+dfs(nums,idx+1,idx );
        }
        memo[idx][prevIdx + 1] = Math.max(skip, take);
        return memo[idx][prevIdx + 1];
    }
}
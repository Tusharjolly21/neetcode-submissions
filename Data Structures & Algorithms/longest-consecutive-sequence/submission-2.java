class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        Arrays.sort(nums);
        int streak = 1;
        int result = 1;
        for(int i = 1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                continue;
            }
            if(nums[i]==nums[i-1]+1){
                streak++;
            }else{
                streak = 1;
            }
            result = Math.max(result,streak);
        }
        return result;
    }
}

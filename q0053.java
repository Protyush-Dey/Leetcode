class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        int max = Integer.MIN_VALUE;
        int curr = 0;
        for(int i = 0;i<n; i++){
            curr = Math.max((curr+nums[i]),nums[i]);
            max = Math.max(max, curr);
        }
    return max;
    }
}

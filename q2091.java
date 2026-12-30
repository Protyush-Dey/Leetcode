class Solution {
    public int minimumDeletions(int[] nums) {
        int n = nums.length;
        int i = 0;
        int j = 0;
        for(int k= 1; k< n; k++){
            if(nums[k]>nums[i]){
                i=k;
                continue;
            }
            if(nums[k]<nums[j]){
                j=k;
                continue;
            }
        }
        int res = Math.min(Math.max(i, j)+1,n-Math.min(i, j));
        int a = (n-Math.max(i, j))+Math.min(i, j)+1;
        return Math.min(res, a);
    }
}

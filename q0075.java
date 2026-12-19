class Solution {
    public void sortColors(int[] nums) {
        int n= nums.length;
        if(n<=1) return;
        int p = 0;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                int t = nums[p];
                nums[p] = nums[i];
                nums[i] = t;
                p++;
            }
        }
            for(int i=p;i<n;i++){
            if(nums[i]==1){
                int t = nums[p];
                nums[p] = nums[i];
                nums[i] = t;
                p++;
            }
        }
        return;
    }
}

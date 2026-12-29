class Solution {
    public int[] searchRange(int[] nums, int target) {
        int i= search(nums, target, true);
        int j= search(nums, target, false);
        return new int[]{i,j}; 
    }
    private int search(int[] nums, int t, boolean f){
        int n = nums.length;
        int r = n-1;
        int l = 0;
        int ans = -1;
        while(l<=r){
            int mid = l+((r-l)/2);
            if(nums[mid]==t){
                ans = mid;
                if(f) r = mid- 1;
                else l = mid+ 1;

            }
            else if(nums[mid]>t){
                r= mid- 1;
            }
            else{
                l= mid+ 1;
            }
        }
        return ans;
    }
}

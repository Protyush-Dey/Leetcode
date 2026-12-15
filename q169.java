class Solution {
    public int majorityElement(int[] nums) {
        int c = 1;
        int n = nums.length;
        int m = nums[0];
        for(int i=1;i<n;i++){
            if(c==0){
                m=nums[i];
                c=1;
            }
            else if(nums[i]==m) c++;
            else c--;
        }
        return m;
    }
}

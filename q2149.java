class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int p = 0;
        int q = 1;
        int[] res= new int[n];
        for(int num : nums){
            if(num<0){
                res[q]=num;
                q+=2;
            }
            else{
                res[p]=num;
                p+=2;
            }
        }
        return res;
    }
}

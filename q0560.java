class Solution {
    public int subarraySum(int[] nums, int k) {
        int n= nums.length;
        int[] res = new int[n+1];
        res[0]= 0;
        for(int i= 1; i<= n; i++){
            res[i] = res[i-1]+ nums[i-1];
        }
        int c= 0;
        for(int i= 0; i<n; i++){
            for(int j=i+1; j<n+1; j++){
                if(res[j]-res[i]==k) c++;
            }
        }
        return c;
    }
}

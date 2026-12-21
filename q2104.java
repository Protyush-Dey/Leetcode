class Solution {
    public long subArrayRanges(int[] nums) {
        long minSum = 0;
        long maxSum = 0;
        int n = nums.length;
        int[] nsl = NSL(nums);
        int[] nsr = NSR(nums);
        int[] ngl = NGL(nums);
        int[] ngr = NGR(nums);
        for(int i=0; i<n; i++){
            long a = i - nsl[i];
            long b = nsr[i] - i;
            long c = i - ngl[i];
            long d = ngr[i] - i;
            minSum += a*b*nums[i];
            maxSum += c*d*nums[i];
        }
        return (maxSum-minSum);
    }
    public int[] NSL(int[] nums){
        int n = nums.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i= 0; i< n; i++){
            while(!st.isEmpty() && nums[st.peek()]>=nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                res[i]=-1;
            }
            else{
                res[i] = st.peek();
            }
            st.push(i);
        }
        return res;
    }
    public int[] NSR(int[] nums){
        int n = nums.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i= n-1; i>= 0; i--){
            while(!st.isEmpty() && nums[st.peek()]>nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                res[i]=n;
            }
            else{
                res[i] = st.peek();
            }
            st.push(i);
        }
        return res;
    }
    public int[] NGL(int[] nums){
        int n = nums.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i= 0; i< n; i++){
            while(!st.isEmpty() && nums[st.peek()]<=nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                res[i]=-1;
            }
            else{
                res[i] = st.peek();
            }
            st.push(i);
        }
        return res;
    }
    public int[] NGR(int[] nums){
        int n = nums.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i= n-1; i>= 0; i--){
            while(!st.isEmpty() && nums[st.peek()]<nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                res[i]=n;
            }
            else{
                res[i] = st.peek();
            }
            st.push(i);
        }
        return res;
    }
}

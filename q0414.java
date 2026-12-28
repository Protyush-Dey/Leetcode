class Solution {
    public int thirdMax(int[] nums) {
        int n = nums.length;
        Integer a = nums[0];
        Integer b = null;
        Integer c = null;
        for(int i= 1; i< n; i++){
            if((a != null && nums[i] == a) ||
               (b != null && nums[i] == b) ||
               (c != null && nums[i] == c)) {
                continue;
            }
            if(a == null || nums[i]>a){
                c= b;
                b= a;
                a= nums[i];
            }
            else if(b == null || nums[i]>b){
                c= b;
                b= nums[i];
            }
            else if(c == null ||nums[i]>c){
                c= nums[i];
            }
        }
        return c==null ? a: c;
    }
}
// class Solution {
//     public int thirdMax(int[] nums) {
//         nums = disc(nums);
//         int n = nums.length;
//         int a = nums[0];
//         int b = Integer.MIN_VALUE;
//         int c = Integer.MIN_VALUE;
//         for(int i= 1; i< n; i++){
//             if(nums[i]>a){
//                 c= b;
//                 b= a;
//                 a= nums[i];
//             }
//             else if(nums[i]>b){
//                 c= b;
//                 b= nums[i];
//             }
//             else if(nums[i]>c){
//                 c= nums[i];
//             }
//         }
//         return n<3 ? a: c;
//     }
//     private int[] disc(int[] nums){
//         int n = nums.length;
//         HashSet<Integer> map = new HashSet<>();
//         for(int i= 0; i<n; i++){
//             map.add(nums[i]);
//         }
//         int m = map.size(); 
//         int i = 0;
//         int[] res= new int[m];
//         for(int num : map){
//             res[i] = num;
//             i++;
//         }
//         return res; 
//     }
// }

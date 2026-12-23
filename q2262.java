class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long res = 0;
        int[] arr = new int[26];
        Arrays.fill(arr, -1);
        for(int i = 0; i< n; i++){
            char c = s.charAt(i);
            int a = arr[c-'a'];
            res+= (long)(i-a)*(n-i);
            arr[c-'a'] = i;
        }
        return res;
    }
}
// import java.util.HashSet;
// class Solution {
//     public long appealSum(String s) {
//         int n = s.length();
//         long res= 0; 
//         for(int i=0; i< n; i++){
//             HashSet<Character> set  = new HashSet<>();
//             for(int j = i; j< n; j++){
//                 set.add(s.charAt(j));
//                 res+= set.size();
//                 // res+=sub(s,ij);
//             }
//         }
//         return res;
//     }
//     // private int sub(String st, int s, int e){
//     //     HashSet<Character> set  = new HashSet<>();
//     //     for(int i = s; i<e+1; i++){
//     //         set.add(st.charAt(i));
//     //     }
//     //     return set.size();
//     // }
// }

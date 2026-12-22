class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int n = word.length();
        int[] arr = new int[26];
        for(int i= 0; i<n; i++){
            char c = word.charAt(i);
            arr[c-'a']++;
        }
        int res = 0;
        for(int i=0;i< chars.length(); i++){
            int a = limits[i];
            char c = chars.charAt(i);
            int b = arr[c-'a'];
            res+= Math.min(b,a);
        }
        return res;
    }
}
// class Solution {
//     public int calculateScore(String word, String chars, int[] limits) {
//         int n = word.length();
//         HashMap<Character, Integer> map = new HashMap<>();
//         for(int i= 0; i<n; i++){
//             char c = word.charAt(i);
//             map.put(c,map.getOrDefault(c,0)+1);
//         }
//         int res = 0;
//         for(int i=0;i< chars.length(); i++){
//             int a = limits[i];
//             char c = chars.charAt(i);
//             int b = map.getOrDefault(c,0);
//             if(a<b) res+=a;
//             else res+=b;
//         }
//         return res;
//     }
// }

class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i= 0; i<n; i++){
            char c = s.charAt(i);
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int m = map.size();
        if(m<=k)return 0;
        int[] arr = new int[m];
         int j = 0;
        for (int val : map.values()) {
            arr[j++] = val;
        }
        Arrays.sort(arr);
        int res = 0;
        for(int i= 0; i< (m-k); i++){
            res+=arr[i];
        }
        return res;
    }
}

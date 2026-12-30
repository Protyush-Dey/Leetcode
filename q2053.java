import java.util.HashMap;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n= arr.length;
        int a = 0;
        String res = "";
        HashMap<String, Integer> map = new HashMap<>();
        for(int i= 0; i< n; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
        }
        for(int i= 0; i< n; i++){
            if(map.get(arr[i])==1)a++;
            else continue;
            if(a==k) res = arr[i];
        }
        return  res;
    }
}

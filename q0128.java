import java.util.HashMap;
class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i=0; i<n; i++){
            map.put(nums[i],-1);
        }
        int res = 0;
        int cur = 0;
        int prev = 0;
        for(int i=0; i<n; i++){
            int x = nums[i];
            if(map.get(x)>0) continue;
            int c= 1;
            cur = x;
            while(map.containsKey(cur+1)){
                cur++;
                c++;
                if(map.get(cur)>0){
                    c+=map.get(cur)-1;
                    break;
                }
                map.put(cur,c);
            }
            map.put(x,c);
            res = Math.max(res, c);
        }
        return res;
    }
}

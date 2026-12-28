class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] res = new int[n+1];
        Arrays.fill(res,0);
        for(int i = 0; i < n; i++){
            int v = lights[i];
            if(v > 0){
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                res[l]++;
                res[r+1]--;
            }
        }
        for(int i = 1; i < n; i++){
            res[i]+= res[i-1];
        }
        int c = 0;
        for(int i = 0; i < n; i++){
            if(res[i]== 0){
                c++;
                i+=2;
            }
        }
        return c;
    }
}

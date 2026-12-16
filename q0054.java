class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<Integer>();
        int t= 0;
        int l= 0;
        int b= matrix.length-1;
        int r= matrix[0].length-1;
        while(t<=b && l<=r){
            for(int i=l;i<=r;i++){
                res.add(matrix[t][i]);
            }
            for(int i=t+1;i<=b;i++){
                res.add(matrix[i][r]);
            }
            if(t==b) break;
            for(int i=r-1;i>=l;i--){
                res.add(matrix[b][i]);
            }
            if(r==l) break;
            for(int i=b-1;i>=t+1;i--){
                res.add(matrix[i][l]);
            }
            t++;b--;l++;r--;
        }
        return res;
    }
}

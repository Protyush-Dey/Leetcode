class Solution {
    public List<List<Integer>> generate(int numRows) {
     List<List<Integer>> arr = new ArrayList<>();
     for(int i = 0; i< numRows; i++){
        List<Integer> list = new ArrayList<>();
        for(int j = 0; j<i+1; j++){
            if(j==0 || j==i){
                list.add(1);
            }
            else{
                int a = arr.get(i-1).get(j)+arr.get(i-1).get(j-1);
                list.add(a);
            }
        }
        arr.add(list);
    }   
    return arr;
    }
}

class Solution {
    public int maxDepth(String s) {
        int max = Integer.MIN_VALUE;
        int curr = 0;
        for(int i = 0; i<s.length(); i++){
            if(s.charAt(i)=='(') curr++;
            else if(s.charAt(i)==')') curr--;
            max = Math.max(max,curr);
        }
        return max;
    }
}

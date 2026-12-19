class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int curr = 0;
        int m = words.length;
        String st = "";
        for(int i=0;i<m;i++){
            curr+=words[i].length();
            if(curr>n)return false;
            st+=words[i];
            if(curr==n) return s.equals(st);
        }
        return false;
    }
}

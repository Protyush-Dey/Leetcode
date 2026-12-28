class Solution {
    public String longestPalindrome(String s) {
     int n = s.length();
     String ans = "";
     for(int i = 0; i<n ; i++){
        int k = i;
        int j = i;
        while(k<n && j>=0 && s.charAt(k)== s.charAt(j)){
            k++;
            j--;
        }
        String s1 = s.substring(j+1,k);
        k = i+1;
        j = i;
        while(k<n && j>=0 && s.charAt(k)== s.charAt(j)){
            k++;
            j--;
        }
        String s2 = s.substring(j+1,k);
        if(ans.length()<s1.length()) ans = s1;
        if(ans.length()<s2.length()) ans = s2;
     }   
     return ans;
    }
}

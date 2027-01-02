class Solution {
    public int secondHighest(String s) {
        int a = -1;
        int r = -1;
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int num = ch - '0';
                if (num > a) {
                    r = a;
                    a = num;
                } else if (num < a && num > r) {
                    r = num;
                }
                }
            }
        return r;
}}

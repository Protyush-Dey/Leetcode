class Solution {
    public int romanToInt(String s) {
        int a = 0;
        for(int i = s.length()-1;i>=0;i--){
            char c = s.charAt(i);
            if(c=='I') a+=1;
            else if(c=='V'){
                if(i>0 && s.charAt(i-1)=='I') {
                    a+=4;
                    i--;
                    }
                else a+=5;
            }
            else if(c=='X'){
                if(i>0 && s.charAt(i-1)=='I') {
                    a+=9;
                    i--;
                }
                else a+=10;
            }
            else if(c=='L'){
                if(i>0 && s.charAt(i-1)=='X') {
                    a+=40;
                    i--;
                }
                else a+=50;
            }
            else if(c=='C'){
                if(i>0 && s.charAt(i-1)=='X') {
                    a+=90;
                    i--;
                }
                else a+=100;
            }
            else if(c=='D'){
                if(i>0 && s.charAt(i-1)=='C') {
                    a+=400;
                    i--;
                }
                else a+=500;
            }
            else if(c=='M'){
                if(i>0 && s.charAt(i-1)=='C') {
                    a+=900;
                    i--;
                }
                else a+=1000;
            }
        }
        return a;
    }
}

class Solution {
    public String removeOuterParentheses(String s) {
        int n = s.length();
        if(n==2) return "";
        int d = 0;
        StringBuilder res = new StringBuilder();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(ch==')'){
                d--; 
            }
            if(d>0){
                    res.append(ch);
                }
            if(ch=='('){
                d++;
            }
        }
        return res.toString();
    }
}

// class Solution {
//     public String removeOuterParentheses(String s) {
//         int n = s.length();
//         if(n==2) return "";
//         int d = 0;
//         String res = "";
//         for(int i=0;i<n;i++){
//             char ch = s.charAt(i);
//             if(ch==')'){
//                 d--; 
//             }
//             if(d>0){
//                     res+=ch;
//                 }
//             if(ch=='('){
//                 d++;
//             }
//         }
//         return res;
//     }
// }

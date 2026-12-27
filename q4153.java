class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
       if(x<70){
        int a = Math.min(70-x,t/fastRate);
        x += a;
        t-=a*fastRate;
       }
       if (x >= 70){
        x += (int)t/slowRate;
       }
       return Math.min(x,100); 
    }
}
// class Solution {
//     public int maxLevel(int x, int fastRate, int slowRate, int t) {
//         int c = 0;
//         while(c<t && x<100){
//             if(x<70){
//                 c+=fastRate;
//                 if(c>t) return x;
//                 x++;
//             }
//             else{
//                 c+=slowRate;
//                 if(c>t) return x;
//                 x++;
//             }
//         }
//         return x;
//     }
// }

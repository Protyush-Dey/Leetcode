class Solution {
    public double myPow(double x, int n) {
        if(n == 0) return 1.0;
        long N = n;
        boolean neg = false;
        if(N<0){
            N =-N;
            neg = true;
        }
        double a = myPow(x,(int)(N/2));
        if(n%2==0){
            a = a*a;
        }
        else{
            a = x*a*a;
        }
        if(neg) a = 1/a;
        return a; 
    }
}

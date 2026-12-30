class Solution {
    public double power(double x,long a){
        if(a==1) return x;
        double call = power(x,a/2);
        if(a%2==0) return call*call;
        else return call*call*x;

    }
    public double myPow(double x, int n) {
        long a = n;
        if(a==0) return 1;
        boolean flag1 = false;
        boolean flag2 = false;
        if(x<0){
            flag1 = true;
            x = -1*x;
        }
        if(n<0){ 
            flag2 = true;
            a = a*-1;
        }
        double res = power(x,a);
        if(flag2==true) res = 1/res;
        if(flag1==true && a%2!=0) res = -res;
        return res;
    }
}
class Solution {
    public double myPow(double x, int n) {
        double res=1;
        long power=n;
        if(power<0){
            x=1/x;
            power=-power;
        }
        for(int i=0;i<power;i++){
            res=res*x;
        }
        return res;
    }
}PowXN.java

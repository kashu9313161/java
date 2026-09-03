// package keshav.leetcode;

//https://leetcode.com/problems/powx-n/submissions/1792165137/?source=submission-noac

class BasePow {
    static void main() {
        double x = 2.100;
        int num =-2;
        System.out.println(myPow(x,num));
    }
    static double myPow(double x, int num) {
        long n = num;
        double ans = 1;
        if(n > 0){
            while(n > 0){
                if((n & 1) == 1){
                    ans *= x;
                }
                n = n >> 1;
                x *= x;
            }
        }else{
            n *= -1;
            while( n > 0){
                if((n&1) == 1){
                    ans = ans / x;
                }
                n = n >>1;
                x *= x;
            }
        }    

        return ans;
    }
    static double ans(double x, int num){
        long n = num;
        double ans = 1.0;
        if( n < 0){
            x = 1/x;
            n = -n;
        }
        while(n > 0){
            if((n&1)==1){
                ans *= x;
            }
            x *= x;
            n = n >> 1;
        }
        return ans;
    }
}
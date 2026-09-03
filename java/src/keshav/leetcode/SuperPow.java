// package keshav.leetcode;
//https://leetcode.com/problems/super-pow/

import java.math.BigInteger;
class SuperPow {
    static void main() {
        int a = 2147483647;
        int[] b = { 2,0,0};
        System.out.println(superPow(a,b));
    }
    static int superPow(int a, int[] b) {
//        BigInteger ans = new BigInteger
        int pow = 0;
        int ans = 1;
        for(int i =0; i < b.length; i++){
            pow = (pow * 10) + b[i];
        }
        System.out.println(pow);
//        System.out.println(Integer.toBinaryString(pow));
        while( pow >0){
            if((pow & 1)==1){
                ans *= a;
            }
            a *=a;
            pow = pow >> 1;
        }
        return ans;
    }
}


// package keshav.leetcode;

public class revInt {
    static void main() {
        int x =123;
        int rev = 0;
        System.out.println(reverse(x,rev));
    }
    static int reverse(int x, int rev){
        if(x== 0){
            return rev;
        }
        int digit = x % 10;
        rev = rev *10 +digit;
        return reverse(x/10,rev);
    }
}

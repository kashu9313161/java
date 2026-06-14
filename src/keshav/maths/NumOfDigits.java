package keshav.maths;

public class NumOfDigits {
    static void main() {
        int n = 6;
//        int count = 0;
//        while(n > 0){
//            n = n >> 1;
//            count ++;
//        }
//        System.out.println(count);
        System.out.println(digits(n));
    }
    static int digits(int n) {
        int base = 2;
        System.out.println(" by formula: ");
        int ans = (int)(Math.log(n) / Math.log(base)) + 1;
        return ans ;
    }
}

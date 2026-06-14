package keshav.maths;

public class PowOf2 {
    static void main() {
        int n = 32;
        if(n ==0){
            System.out.println(false);
        }
        boolean ans = (n & (n - 1)) == 0;
        System.out.println(ans);
    }
}

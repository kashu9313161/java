package keshav.maths;

public class Base {
    static void main() {
        int pow = 6;
        int base = 3;
        int ans =1;

        while(pow > 0){

            if((pow & 1) == 1){
                ans *= base ;
            }

            pow = pow >> 1;
            base *= base;
        }
        System.out.println(ans);
    }
}
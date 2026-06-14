package keshav.maths;

public class Prime {
    static void main() {
        int n = 20;
        boolean Prime = true;
        for (int i = 2; i < n/2; i++) {
            if(n % i == 0){
                Prime = false;
                break;
            }
        }
        if(Prime){
            System.out.println("Prime");
        }else{
            System.out.println("Not Prime");
        }


        // for all num
        for (int i = 1; i <= n ; i++) {
            System.out.println(i + " " + isPrime(i));
//            System.out.println(i + " " + primenum(i));

        }
    }
    static boolean isPrime(int n){
        if( n <= 1){
            return false;
        }
        int c =2;
        while( c* c <= n){
            if( n % c == 0){
                return false;
            }
            c++;
        }
        return true;
    }

}

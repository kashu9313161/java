package keshav.maths;

// total prime numbers

public class Seive {
    static void main() {
        int n = 40;
        boolean[] prime = new boolean[n + 1];
        System.out.println(prime[0]);
        sieve(n,prime);
    }
    //false in arr means number is prime
    static void sieve(int n, boolean[] prime){
        for (int i = 2; i *i <= n; i++) {
            if(!prime[i]){
                for (int j = i*2; j <= n; j = j +i) {
                    prime[j] = true;
                }
            }
        }
        for (int i = 2; i <= n; i++) {
            if(!prime[i]){
                System.out.print( i + " ");
            }
        }
    }
}

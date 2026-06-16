package keshav.maths;

public class BinarySqrt {
    static void main() {
        int n =40;
        int parse = 3; // till how many digits should it come after point
        System.out.printf("%.3f", sqrt(n, parse));
    }

//    Time: O(log(n))

    static double sqrt(int n,int parse){
        int s = 0;
        int e = n;
        double root = 0.0;
        while(s <= e){
            int m = s +( e - s )/2;
            if(m * m == n){
                return m;
            }if( m * m > n){
                e = m -1;
            }else{
                s = m +1;
                root = m;
            }
        }
        double incre = 0.1;
//        for (int i = 0; i < parse; i++) {
            while(root * root <= n){
                root += incre;
            }
            root -= incre;
            incre /= 10;
//        }
        return root;
    }
}

package keshav.loops02;

public class CountNums {
     static void main(String[] args) {
         int n = 45535;
        int target = 5;
        int count = 0;
        while (n > 0) {
            int rem = n % 10;
            if (rem == target) {
                count++;
            }
            n = n / 10; // n /= 10
        }

        System.out.println(count);
    }
}

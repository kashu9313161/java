package keshav.firstcode01;

import java.util.Scanner;
public class sum {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.println("num1: ");
        float num1 = sc.nextFloat();
        System.out.println("num2: ");
        float num2 = sc.nextFloat();
        float sum = num1 + num2;

        System.out.println("Sum = " + sum);
    }
}

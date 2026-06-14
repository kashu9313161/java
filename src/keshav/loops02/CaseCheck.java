package keshav.loops02;

import java.util.Scanner;

public class CaseCheck {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char ch = in.next().trim().charAt(0);
        //.trim() → Removes leading and trailing spaces (so " H " becomes "H").
        // .charAt(0) → Takes the first character of that string. as it will take "k" from "keshav"

        if (ch >= 'a' && ch <= 'z') {
            System.out.println("Lowercase");
        } else {
            System.out.println("Uppercase");
        }

    }
}
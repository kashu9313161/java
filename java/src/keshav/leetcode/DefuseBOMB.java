// package keshav.leetcode;
import java.util.*;
import java.util.ArrayList;

public class DefuseBOMB {
    static void main() {
        int[] code = {5,7,1,4};
        int k =3;
        System.out.println(Arrays.toString(decrypt(code,k)));;
    }
    static int[] decrypt(int[] code, int k){
        int n = code.length;
        int[] result = new int[n];
        if(k==0) return result;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            if(k > 0) {
                for (int j = 1; j <= k; j++) {
                    sum = sum + (code[(i+j) %n]);
                }
            }else{
                for (int j = 1; j <= -k ; j++) {
                    sum = sum + (code[(i -j +n) % n]);
                }
            }
            result[i] = sum;
        }
        return result;
    }
}

//import java.util.*;
//
//static int[] decrypt(int[] code, int k) {
//    int n = code.length;
//    int[] result = new int[n];
//
//    if (k == 0) return result;
//
//    for (int i = 0; i < n; i++) {
//        int sum = 0;
//
//        if (k > 0) {
//            for (int j = 1; j <= k; j++) {
//                sum += code[(i + j) % n];
//            }
//        } else {
//            for (int j = 1; j <= -k; j++) {
//                sum += code[(i - j + n) % n];
//            }
//        }
//
//        result[i] = sum;
//    }
//
//    return result;
//}


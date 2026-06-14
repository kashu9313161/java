package keshav.array04;

public class maxVal {
    static void main() {
        int[] arr ={2,4,6,8,9,10,25};
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}

package keshav.LinearSear05;

public class EvenDigits {
    static void main() {
        int[] nums = {2256,255,41,322546};
        System.out.println(findNums(nums));
    }
    static int findNums(int[] nums){
        int count =0;
        for (int i = 0; i < nums.length; i++) {
            int digits =0;
            int n = nums[i];
           while(n > 0){
               n = n/10;
               digits++;
           }
        if (digits %2 == 0){
            count++;
        }
        }
        return count;
    }
}

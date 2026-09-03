// package keshav.leetcode;

import java.util.Arrays;

public class countPairs {
    static void main() {
        int[] nums ={0,1,7,4,4,5};
        int lower = 3, upper = 6;
        System.out.println(countFairPairs(nums,lower,upper));

    }
    static long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        return countPair(nums, upper) - countPair(nums, lower - 1);
    }
    static long countPair(int[] nums, int target){
        long count = 0;
        int left = 0, right = nums.length-1;
        while(left < right){
            if(nums[left] + nums[right] > target){
                right-- ;
            }else{
                count += right -left;
                left++;
            }
        }
        return count;
    }
}

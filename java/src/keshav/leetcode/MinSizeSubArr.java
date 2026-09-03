// package keshav.leetcode;

class MinSizeSubArr {
    static void main() {
        int target = 7;
        int[] nums = {2,3,1,2,4,3};
        System.out.println(minSubArrayLen(target,nums));
    }
    static int minSubArrayLen(int target, int[] nums) {
        int minLen = Integer.MAX_VALUE;
        for(int i = 0; i< nums.length; i++){
            int sum = 0;
            for(int j= i; j < nums.length ; j++){
                sum += nums[j];
                if(sum >= target){
                    int min = j- i +1;
                    minLen = Math.min(min, minLen);
                    break;
                }
            }
        }
        return (minLen == Integer.MAX_VALUE) ? 0: minLen;
    }
    static int minSub( int target, int[] nums){
        int start = 0;
        int sum = 0;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            while(sum >= target){
                int length = i - start  +1;
                min = Math.min(length,min);
                sum -= nums[start];
                start++;
            }
        }
        return (min == Integer.MAX_VALUE) ? 0 : min;
    }
}
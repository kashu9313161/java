
///*
package keshav.Binary06;

// https://www.geeksforgeeks.org/find-position-element-sorted-array-infinite-numbers/

public class InfiniteArr {
    static void main() {
        int[] nums = {3, 5, 7, 9, 10, 90,
                100, 130, 140, 160, 170};
        int target = 100;
        System.out.println(range(nums, target));
    }
    static int range(int[] nums,int target){
        int start = 0;
        int end = 1;
        while(end < nums.length && target > nums[end]){
            //end < nums.length && target > nums[end]
            int temp = end +1;// this is my new start
            // double the box value
            // end = previous end + sizeofbox*2
            end = end + (end - start + 1) * 2;
            start =temp;
        }
        if(end >= nums.length){
            end = nums.length -1;
        }

        return binarySearch(nums, target,start,end);
    }
    static int binarySearch(int[] nums, int target,int start,int end){
        while(start <= end) {
            // find the middle element
//            int mid = (start + end) / 2; // might be possible that (start + end) exceeds the range of int in java
            int mid = start + (end - start) / 2;

            if (target < nums[mid]) {
                end = mid - 1;
            } else if (target > nums[mid]) {
                start = mid + 1;
            } else {
                // and found
                return mid;
            }
        }
        return -1;
    }
}
//*/

/*
package keshav.Binary;

public class InfiniteArr {
    public static void main(String[] args) {
        int[] nums = {3, 5, 7, 9, 10, 90,
                100, 130, 140, 160, 170};
        int target = 100;
        System.out.println(range(nums, target));
    }

    static int range(int[] nums, int target){
        int start = 0;
        int end = 1;

        // Expand the range until target <= nums[end]
        while(end < nums.length && target > nums[end]){
            int temp = end + 1;
            end = end + (end - start + 1) * 2; // exponential growth
            start = temp;
        }

        // Ensure end is within array size
        if(end >= nums.length){
            end = nums.length - 1;
        }

        return binarySearch(nums, target, start, end);
    }

    static int binarySearch(int[] nums, int target, int start, int end){
        while(start <= end) {
            int mid = start + (end - start) / 2;

            if (target < nums[mid]) {
                end = mid - 1;
            } else if (target > nums[mid]) {
                start = mid + 1;
            } else {
                return mid; // found
            }
        }
        return -1; // not found
    }
}

*/
// package keshav.leetcode;

class StepsCount {
    static void main() {
        int num =14;
        System.out.println(helper(num , 0));
    }
    static int helper(int num, int c){
        if(num == 0){
            return c;
        }
        int n = num %2;
        if(n == 0){
            return helper(num/2, c+1);
        }
        return helper(num -1, c+1);
    }
}
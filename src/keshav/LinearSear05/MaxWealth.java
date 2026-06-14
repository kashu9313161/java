package keshav.LinearSear05;
// https://leetcode.com/problems/richest-customer-wealth/

public class MaxWealth {
    static void main() {

    }
    public int maxwealth(int[][] account){
        int ans = Integer.MIN_VALUE;
        for (int[] ints : account) {
            int sum = 0;
            for(int anInt : ints){
                sum += anInt;
            }
            if(sum > ans);
            ans = sum;
        }
        return ans;
    }
}

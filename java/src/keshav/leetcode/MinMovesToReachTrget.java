// package keshav.leetcode;

public class MinMovesToReachTrget {
    static void main() {
        int target = 10;
        minmoves(target);
        System.out.println(moves);
    }
    static int moves =0;
    static void minmoves(int target){
        if(target <=1){
            return;
        }
        if(target % 2 == 0){
            moves++;
            minmoves(target /2);
        }else{
            moves++;
            minmoves(target-1);
        }
    }
}


class Solution {
    public int minMoves(int target, int maxDoubles) {

        int moves = 0;

        while (target > 1) {
            if (target % 2 == 0 && maxDoubles > 0) {
                target /= 2;
                maxDoubles--;
            } else {
                target -= 1;
            }
            moves++;
        }

        return moves;
    }
}

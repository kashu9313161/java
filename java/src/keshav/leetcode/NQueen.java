// package keshav.leetcode;/

public class NQueen {
    static void main() {

    }
    static int queeen(boolean[][] board, int row){
        if(row == board.length){
            display(board);
            return 1;
        }
        return 0;
    }
    private static void display(boolean[][] board){
        for(boolean[] row : board){
            for(boolean element : row){
                if(element){
                    System.out.println("Q ");
                }else{
                    System.out.println("x ");
                }
            }
            System.out.println();
        }
    }
}

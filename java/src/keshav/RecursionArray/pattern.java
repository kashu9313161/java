package keshav.RecursionArray;

public class pattern {
    static void main() {
        int r =4;
        pattern2(r,0);
    }
    static void pattern(int r,int c){
        if(r == 0){
            return ;
        }
        if(r > c){
            System.out.print("*");
            pattern(r, c+1);
        }
        else{
            System.out.println();
            pattern(r-1,0);
        }
    }

    static void pattern2(int r,int c){
        if(r == 0){
            return ;
        }
        if(r > c){
            pattern2(r, c+1);
            System.out.print("*");
        }
        else{
            pattern2(r-1,0);
            System.out.println();
        }
    }
}

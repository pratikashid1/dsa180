package Patterns.Patterns.Medium;

public class hollowDiamond {
    static void printHollowDiamond(int n) {

        int size = 2 * n - 1;

        //outer loop
        for(int i = 0; i < size; i++) {
            int d = Math.abs(n - 1 - i);

            // spaces
            for(int j = 0; j < d; j++) {
                System.out.print(" ");
            }

            System.out.print("*");

            //Gap
            int gap = 2 * (n - 1 - d);

            if(gap > 0) {
                for(int j = 0; j < gap - 1; j++) {
                    System.out.print(" ");
                }
                System.out.print(" *");
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        int n = 5;
        printHollowDiamond(n);
    }
}

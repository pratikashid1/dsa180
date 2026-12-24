package Patterns.Patterns.Medium;

public class pyramid {
    static void printPyramid(int n) {
        for(int i = 1; i <= n; i++) {

            // for spaces
            for(int k = 1; k <= n - i; k++) {
                System.out.print(" ");
            }

            // for stars
            for(int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    static void main(String[] args) {
        int n = 5;
        printPyramid(n);
    }
}


/*
*      *
*    * * *
*  * * * * *
* * * * * * *
*
* */
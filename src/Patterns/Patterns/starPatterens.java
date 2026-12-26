package Patterns.Patterns;

public class starPatterens {

    static void pattern1(int n) {
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Right angle triangle
    static void pattern2(int n) {
        for(int i = 0; i < n; i++) {
            for(int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Number triangle
    static void pattern3(int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // Inverted number triangle
    static void pattern4(int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }

    // Inverted star triangle
    static void pattern5(int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = 0; j <= n - i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    //Inverted number triangle
    static void pattern6(int n) {
        for(int i = 0; i < n; i++) {
            for(int j = 1; j <= n - i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // Pyramid
    static void pattern7(int n) {
        for(int i = 0; i < n; i++) {
            // for spaces
            for(int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }
            // for stars
            for(int k = 0; k < 2 * i + 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Inverted pyramid
    static void pattern8(int n) {
        for(int i = 0; i < n; i++) {
            // for spaces
            for(int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            // for stars
            for(int k = 0; k < 2 * n - (2 * i + 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        int n = 5;
        pattern8(n);
    }
}

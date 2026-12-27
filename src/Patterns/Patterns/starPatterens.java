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

    // Diamond pattern
    static void pattern9(int n) {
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
        // for below half
        for(int i = 0; i <= n - 1; i++) {
            // for spaces
            for(int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            // for stars
            for(int k = 0; k < 2 * n - (2 * i + 1); k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Half Diamond
    static void pattern10(int n) {
        for(int i = 1; i <= 2 * n - 1; i++) {
            int stars = i;
            if(i > n) stars = 2 * n - i;
            for(int j = 1; j <= stars; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Binary triangle
    static void pattern11(int n) {
        int start = 1;
        for(int i = 0; i < n; i++) {
            if(i % 2 == 0) start = 1;
            else start = 0;
            for(int j = 1; j <= i; j++) {
                System.out.print(start);
                start = 1 - start;
            }
            System.out.println();
        }
    }

    // Number crown
    static void pattern12(int n) {
        int spaces = 2 * (n - 1);
        for(int i = 1; i <= n; i++) {
            // numbers
            for(int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            // spaces
            for(int k = 1; k <= spaces; k++) {
                System.out.print(" ");
            }
            // numbers
            for(int l = i; l >= 1; l--) {
                System.out.print(l);
            }
            System.out.println();
            spaces -= 2;
        }
    }

    static void main(String[] args) {
        int n = 5;
        pattern12(n);
    }
}

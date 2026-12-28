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

    // Consecutive number triangle
    static void pattern13(int n) {
        int num = 1;
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }

    // Character triangle
    static void pattern14(int n) {
        for(int i = 0; i < n; i++) {
            for(char ch = 'A'; ch <= 'A' + i; ch++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }

    // Inverted character triangle
    static void pattern15(int n) {
        for(int i = 0; i < n; i++) {
            for(char ch = 'A'; ch <= 'A' + (n - i - 1); ch++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }

    // Row character triangle
    static void pattern16(int n) {
        for(int i = 0; i < n; i++) {
            char ch = (char) ('A' + i);
            for(int j = 0; j <= i; j++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }

    // Character pyramid
    static void pattern17(int n) {
        for(int i = 0; i < n; i++) {
            // for spaces
            for(int j = 0; j < n - i - 1; j++) {
                System.out.print(" ") ;
            }
            // for chars
            char ch = 'A';
            int breakpoint = (2 * i + 1) / 2;
            for(int k = 1; k <= 2 * i + 1; k++) {
                System.out.print(ch);
                if(k <= breakpoint) ch++;
                else ch--;
            }
            System.out.println();
        }
    }

    // Inverted character pyramid
    static void pattern18(int n) {
        char ch1 = (char) ('A' + (n - 1));
        for(int i = 0; i < n; i++) {
            for(char ch = (char) (ch1 - i); ch <= ch1; ch++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }

    // Double-sided star triangle
    static void pattern19(int n) {
        // top half
        int spaces = 0;
        for(int i = 0; i < n; i++) {
            // stars
            for (int str = 1; str <= n - i; str++) {
                System.out.print("*");
            }
            // spaces
            for(int spa = 0; spa < spaces; spa++) {
                System.out.print(" ");
            }
            // stars
            for(int str = 1; str <= n - i; str++) {
                System.out.print("*");
            }
            spaces += 2;
            System.out.println();
        }
        spaces = 2 * n - 2;
        for(int i = 1; i <= n; i++) {
            // stars
            for(int str = 1; str <= i; str++) {
                System.out.print("*");
            }
            // spaces
            for(int spa = 0; spa < spaces; spa++) {
                System.out.print(" ");
            }
            // stars
            for(int str = 1; str <= i; str++) {
                System.out.print("*");
            }
            spaces -= 2;
            System.out.println();
        }
    }

    // Inverted Double-sided triangle
    static void pattern20(int n) {
        int spaces = 2 * n - 2;
        for(int i = 1; i <= 2 * n - 1; i++) {
            int stars = i;
            if(i > n) stars = 2 * n - i;
            // stars
            for(int str = 1; str <= stars; str++) {
                System.out.print("*");
            }
            // spaces
            for(int spa = 1; spa <= spaces; spa++) {
                System.out.print(" ");
            }
            // stars
            for(int str = 1; str <= stars; str++) {
                System.out.print("*");
            }
            System.out.println();
            if(i < n)  spaces -= 2;
            else spaces += 2;
        }
    }

    // Hollow square
    static void pattern21(int n) {
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(i == 0 || i == n - 1 || j == 0 || j == n - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    // Number pattern
    static void pattern22(int n) {
        for(int i = 0; i < 2 * n - 1; i++) {
            for(int j = 0; j < 2 * n - 1; j++) {
                int top = i;
                int left = j;
                int right = (2 * n - 2) - j;
                int down = (2 * n - 2) - i;
                System.out.print(n - Math.min(Math.min(top, down), Math.min(left, right)) + " ");
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        int n = 4;
        pattern22(n);
    }
}

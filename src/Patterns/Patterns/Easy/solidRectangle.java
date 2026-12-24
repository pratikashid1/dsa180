package Patterns.Patterns.Easy;

public class solidRectangle {
    static void printSolidRectangle(int n, int m) {
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= m; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        int n = 3, m = 5;
        printSolidRectangle(n, m);
    }
}

package Patterns.Patterns.Easy;

public class hollowRectangle {
    static void printHollowRectangle(int n, int m) {
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= m; j++) {
                if(i == 1 || i == n || j == 1 || j == m) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        int n = 6, m = 20;
        printHollowRectangle(n, m);
    }
}

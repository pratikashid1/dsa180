package Basics.Maths;

public class factorial {
    static int printfact(int n) {
        int fact = 1;

        for(int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }

    static void main(String[] args) {
        int n = 3;
        System.out.print(printfact(n));
    }
}

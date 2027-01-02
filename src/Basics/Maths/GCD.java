package Basics.Maths;

public class GCD {
    static int printGCD(int n1, int n2) {
        for(int i = Math.max(n1, n2); i >= 1; i--) {
            if(n1 % i == 0 && n2 % i == 0) {
                return i;
            }
        }
        return 1;
    }

    static void main(String[] args) {
        int n1 = 9, n2 = 8;
        System.out.print(printGCD(n1, n2));
    }
}

package Basics.Maths;

public class LCM {
    static int printLCM(int n1, int n2) {
        for(int i = Math.max(n1, n2); i <= n1 * n2; i++) {
            if(i % n1 == 0 && i % n2 == 0) {
                return i;
            }
        }
        return 1;
    }

    static void main(String[] args) {
        int n1 = 4, n2 = 6;
        System.out.print(printLCM(n1, n2));
    }
}

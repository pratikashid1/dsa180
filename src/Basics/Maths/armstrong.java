package Basics.Maths;

public class armstrong {
    // number == digits ^ 3 (additions)
    static boolean isArmstrong(int n) {
        int sum = 0;
        int og = n;

        while(n != 0) {
            int last = n % 10;
            sum = sum + (last * last * last);
            n /= 10;
        }

        if(sum == og) return true;
        else return false;
    }

    static void main(String[] args) {
        int n = 183;
        System.out.print(isArmstrong(n));
    }
}

package Patterns.Math.Medium;

public class armstrongNum {
    static String printArmstrongNum(int n) {
        int og = n;

        int sum = 0;

        while(n > 0) {
            int d = n % 10;
            n = n / 10;

            sum = sum + d * d * d;
        }

        if(sum == og)
            return "Yes";

        else
            return "NO";
    }

    static void main(String[] args) {
        int n = 150;
        System.out.print(printArmstrongNum(n));
    }
}

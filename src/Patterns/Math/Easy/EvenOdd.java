package Patterns.Math.Easy;

import java.util.Scanner;

public class EvenOdd {

    public static boolean isEven(int n) {
        // finding remainder if n
        int rem = n % 2;
        if(rem == 0) {
            return true;
        } else {
            return false;
        }
    }
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if(isEven(n)) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
}

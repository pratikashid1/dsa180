package Patterns.Math.Easy;

public class sumOfCon {
    static boolean isSumOfCon(int n) {
        // try every number
        for(int i = 1; i < n; i++) {
            int sum = 0;

            for(int j = i; j < n; j++) {

                sum += j;

                if(sum == n && j > i) {
                    return true;
                }

                if(sum > n) {
                    break;
                }
            }
        }
        return false;
    }

    static void main(String[] args) {
        int n = 8;

        if(isSumOfCon(n)) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}

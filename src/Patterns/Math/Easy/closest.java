package Patterns.Math.Easy;

public class closest {
    static int closestNumber(int n, int m) {
        int closest = 0;
        int minDiff = Integer.MAX_VALUE;

        // check number around n
        for(int i = n - Math.abs(m); i <= n + Math.abs(m); ++i) {
            if(i % m == 0) {
                int diff = Math.abs(n - i);

                if(diff < minDiff || (diff == minDiff && Math.abs(i) > Math.abs(closest))) {
                    closest = i;
                    minDiff = diff;
                }
            }
        }
        return closest;
    }

    static void main(String[] args) {
        int n = 13, m = 4;
        System.out.print(closestNumber(n, m));
    }
}

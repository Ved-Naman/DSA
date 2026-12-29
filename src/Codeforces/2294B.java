import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long x = sc.nextLong();
            long k = sc.nextLong();

            long minSum, maxSum;
            if (k % 2 == 1) {
                minSum = (3 * k - 1) / 2;
                maxSum = (5 * k + 1) / 2;
            } else {
                minSum = (3 * k) / 2;
                maxSum = (5 * k) / 2;
            }

            if (x >= minSum && x <= maxSum) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }

        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }

            long y = 0;
            for (int i = n - 1; i >= 0; i--) {
                y = 2 * a[i] - y;
            }

            long p = y / 2;
            System.out.println(p);
        }

        sc.close();
    }
}
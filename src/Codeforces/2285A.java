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
            if (n <= 3) {
                System.out.println(-1);
                continue;
            }
            if (n == 5) {
                System.out.println("4 5 3 1 2");
                continue;
            }

            int[] p = new int[n + 1];
            p[1] = 4;
            p[2] = 3;
            p[3] = 2;
            p[4] = 1;

            int idx = 5;
            while (idx + 1 <= n) {
                p[idx] = idx + 1;
                p[idx + 1] = idx;
                idx += 2;
            }
            if (idx == n) {
                p[n] = n;
            }

            StringBuilder sb = new StringBuilder();
            for (int i = 1; i <= n; i++) {
                if (i > 1) {
                    sb.append(' ');
                }
                sb.append(p[i]);
            }
            System.out.println(sb.toString());
        }

        sc.close();
    }
}
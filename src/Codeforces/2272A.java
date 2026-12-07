import java.util.Scanner;

public class MaximizeOneMex {

    private static int getKthLargestPrefixMex(int[] arr, int k) {
        int n = arr.length;
        boolean[] seen = new boolean[n + 2];
        int mex = 0;
        int[] f = new int[n];

        for (int i = 0; i < n; i++) {
            int val = arr[i];
            if (val <= n + 1) {
                seen[val] = true;
            }
            while (mex <= n + 1 && seen[mex]) {
                mex++;
            }
            f[i] = mex;
        }

        return f[n - k];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }

        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int bestVal = getKthLargestPrefixMex(a, k);
            int bestI = -1;
            int bestJ = -1;

            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    int tmp = a[i];
                    a[i] = a[j];
                    a[j] = tmp;

                    int candidate = getKthLargestPrefixMex(a, k);
                    if (candidate > bestVal) {
                        bestVal = candidate;
                        bestI = i + 1;
                        bestJ = j + 1;
                    }

                    a[j] = a[i];
                    a[i] = tmp;
                }
            }

            if (bestI == -1) {
                System.out.println(-1);
            } else {
                System.out.println(bestI + " " + bestJ);
            }
        }
        sc.close();
    }
}
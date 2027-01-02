import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int maxVal = 0;

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                maxVal = Math.max(maxVal, a[i]);
            }

            if (a[0] == maxVal || a[n - 1] == maxVal) {
                System.out.println(maxVal - 1);
            } else {
                System.out.println(maxVal - 2);
            }
        }
    }
}
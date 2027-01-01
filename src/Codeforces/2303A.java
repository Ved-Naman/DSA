import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            int n = s.length();
            if (s.charAt(n - 1) == 'L') {
                System.out.println(-1);
                continue;
            }
            long cur = 1;
            for (int i = n - 1; i >= 0; i--) {
                if (s.charAt(i) == 'S') {
                    cur = 2 * cur + 1;
                } else {
                    cur = cur + 1;
                }
            }
            System.out.println(cur);
        }
    }
}
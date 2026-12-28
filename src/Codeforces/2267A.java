import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            char c = sc.next().charAt(0);
            String s = sc.next();

            int coins = 0;
            for (int i = 0; i < n / 2; i++) {
                char left = s.charAt(i);
                char right = s.charAt(n - 1 - i);
                if (left != right) {
                    if (left == c || right == c) {
                        coins += 1;
                    } else {
                        coins += 2;
                    }
                }
            }

            System.out.println(coins);
        }
        sc.close();
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < t; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            if (a <= b) {
                out.append(-1).append('\n');
            } else {
                out.append(Math.min(b, a - b)).append('\n');
            }
        }
        System.out.print(out.toString());
    }
}
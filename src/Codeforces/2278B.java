import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            int z = sc.nextInt();
            int n = x + y + z;
            char move;
            if (x >= y && x >= z) {
                move = 'P';
            } else if (y >= x && y >= z) {
                move = 'R';
            } else {
                move = 'S';
            }
            for (int i = 0; i < n; i++) {
                out.append(move);
            }
            out.append('\n');
        }
        System.out.print(out);
        sc.close();
    }
}
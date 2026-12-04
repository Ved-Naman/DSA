import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (!line.isEmpty()) {
                st = new StringTokenizer(line);
                break;
            }
        }
        if (st == null) {
            return;
        }
        int t = Integer.parseInt(st.nextToken());
        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            while (st == null || !st.hasMoreTokens()) {
                String nextLine = br.readLine();
                if (nextLine == null) {
                    return;
                }
                st = new StringTokenizer(nextLine);
            }
            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());
            out.append(solve(a, b)).append('\n');
        }
        System.out.print(out.toString());
    }

    private static long solve(long a, long b) {
        if (a == 0 && b == 0) {
            return 0;
        }
        if (a >= 1 && b <= a && (b % 2) == (a % 2)) {
            return a;
        }
        long nextOp = a + 1;
        if (b <= nextOp && (b % 2) == (nextOp % 2)) {
            return nextOp;
        }
        return -1;
    }
}
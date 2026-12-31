import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    private static BufferedReader br;
    private static StringTokenizer st;

    private static String nextToken() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return null;
            }
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    private static int nextInt() throws IOException {
        String tok = nextToken();
        return tok == null ? -1 : Integer.parseInt(tok);
    }

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();

        int t = nextInt();
        if (t < 0) {
            return;
        }

        while (t-- > 0) {
            int n = nextInt();
            int m = nextInt();
            if (n < 0 || m < 0) {
                break;
            }

            String[] layers = new String[n];
            int[] counts = new int[n];
            Integer[] order = new Integer[n];

            for (int i = 0; i < n; i++) {
                String line = nextToken();
                if (line == null) {
                    line = "";
                }
                layers[i] = line;
                order[i] = i;

                int cnt = 0;
                int len = Math.min(m, line.length());
                for (int j = 0; j < len; j++) {
                    if (line.charAt(j) == '#') {
                        cnt++;
                    }
                }
                counts[i] = cnt;
            }

            Arrays.sort(order, (a, b) -> {
                if (counts[a] != counts[b]) {
                    return Integer.compare(counts[b], counts[a]);
                }
                return layers[b].compareTo(layers[a]);
            });

            boolean ok = true;
            for (int i = 0; i + 1 < n && ok; i++) {
                String lower = layers[order[i]];
                String upper = layers[order[i + 1]];
                int cols = Math.min(m, Math.min(lower.length(), upper.length()));
                for (int j = 0; j < cols; j++) {
                    if (upper.charAt(j) == '#' && lower.charAt(j) != '#') {
                        ok = false;
                        break;
                    }
                }
            }

            out.append(ok ? "YES\n" : "NO\n");
        }

        System.out.print(out);
    }
}
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String firstLine = br.readLine();
        if (firstLine == null) {
            return;
        }
        st = new StringTokenizer(firstLine);
        int t = Integer.parseInt(st.nextToken());

        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = nextInt(br);
            long[] arr = new long[n];
            for (int i = 0; i < n; i++) {
                arr[i] = nextLong(br);
            }

            boolean ok = true;
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] < i + 1) {
                    ok = false;
                    break;
                }
                arr[i + 1] += arr[i] - (i + 1);
            }

            if (ok && arr[n - 1] >= n) {
                out.append("YES\n");
            } else {
                out.append("NO\n");
            }
        }

        System.out.print(out.toString());
    }

    private static StringTokenizer tokenizer;

    private static String nextToken(BufferedReader br) throws IOException {
        while (tokenizer == null || !tokenizer.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return null;
            }
            tokenizer = new StringTokenizer(line);
        }
        return tokenizer.nextToken();
    }

    private static int nextInt(BufferedReader br) throws IOException {
        String token = nextToken(br);
        return token == null ? 0 : Integer.parseInt(token);
    }

    private static long nextLong(BufferedReader br) throws IOException {
        String token = nextToken(br);
        return token == null ? 0L : Long.parseLong(token);
    }
}
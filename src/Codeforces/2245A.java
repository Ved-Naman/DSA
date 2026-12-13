import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();

        int t = Integer.parseInt(br.readLine().trim());
        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            String s = br.readLine().trim();

            if (2 * k > n) {
                out.append(-1).append('\n');
                continue;
            }

            int flips = 0;
            for (int i = 0; i < k; i++) {
                if (s.charAt(i) == 'L') {
                    flips++;
                }
            }
            for (int i = n - k; i < n; i++) {
                if (s.charAt(i) == 'R') {
                    flips++;
                }
            }

            out.append(flips).append('\n');
        }

        System.out.print(out);
    }
}
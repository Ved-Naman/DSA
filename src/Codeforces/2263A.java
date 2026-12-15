import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();

        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            StringTokenizer st = new StringTokenizer(br.readLine());

            int ones = 0;
            for (int i = 0; i < n; i++) {
                if (Integer.parseInt(st.nextToken()) == 1) {
                    ones++;
                }
            }

            if (2 * ones >= n) {
                out.append("Bessie\n");
            } else {
                out.append("Elsie\n");
            }
        }

        System.out.print(out);
    }
}
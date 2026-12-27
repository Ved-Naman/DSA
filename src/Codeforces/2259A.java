import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;

        int t = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            String s = br.readLine().trim();

            int ans = 0;
            for (int i = 0; i < n; i += k) {
                boolean allOnes = true;
                for (int j = i; j < i + k; j++) {
                    if (s.charAt(j) == '0') {
                        allOnes = false;
                        break;
                    }
                }
                if (allOnes) {
                    ans++;
                }
            }

            out.append(ans).append('\n');
        }

        System.out.print(out.toString());
    }
}
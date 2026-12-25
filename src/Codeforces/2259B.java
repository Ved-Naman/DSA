import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            StringTokenizer st = new StringTokenizer(br.readLine());

            int odd = 0;
            int mod0 = 0;
            int mod2 = 0;

            for (int i = 0; i < n; i++) {
                int x = Integer.parseInt(st.nextToken());
                if ((x & 1) == 1) {
                    odd++;
                } else if (x % 4 == 0) {
                    mod0++;
                } else {
                    mod2++;
                }
            }

            int ans = Math.max(odd, Math.max(mod0, mod2));
            sb.append(ans).append('\n');
        }

        System.out.print(sb.toString());
    }
}
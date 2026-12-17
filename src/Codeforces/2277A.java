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

            int[] cnt = new int[n + 1];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                int x = Integer.parseInt(st.nextToken());
                cnt[x]++;
            }

            int pool = 0;
            int mex = 0;
            for (int v = 0; v <= n; v++) {
                if (cnt[v] >= 1 && pool + cnt[v] >= k) {
                    pool = pool + cnt[v] - k;
                    mex = v + 1;
                } else {
                    break;
                }
            }

            out.append(mex).append('\n');
        }

        System.out.print(out.toString());
    }
}
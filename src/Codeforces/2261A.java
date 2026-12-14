import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());

        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String s = br.readLine().trim();

            int firstOne = -1;
            int lastOne = -1;

            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '1') {
                    if (firstOne == -1) {
                        firstOne = i;
                    }
                    lastOne = i;
                }
            }

            out.append(lastOne - firstOne).append('\n');
        }

        System.out.print(out);
    }
}
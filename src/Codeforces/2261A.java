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

            int countOnes = 0;
            int minVal = Integer.MAX_VALUE;
            int maxVal = Integer.MIN_VALUE;

            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '1') {
                    int val = i + 1;
                    countOnes++;
                    if (val < minVal) {
                        minVal = val;
                    }
                    if (val > maxVal) {
                        maxVal = val;
                    }
                }
            }

            int ans;
            if (countOnes <= 1) {
                ans = 0;
            } else if (countOnes == 2) {
                ans = 1;
            } else {
                ans = maxVal - minVal;
            }

            out.append(ans).append('\n');
        }

        System.out.print(out);
    }
}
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
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            st = new StringTokenizer(br.readLine());
            long a1 = Long.parseLong(st.nextToken());

            st = new StringTokenizer(br.readLine());
            long b1 = Long.parseLong(st.nextToken());

            long movesToDefeatBea = a1 + (n - 1);
            long movesToDefeatVer = b1 + (m - 1);

            if (movesToDefeatVer <= movesToDefeatBea) {
                sb.append("1\n");
            } else {
                sb.append("2\n");
            }
        }

        System.out.print(sb);
    }
}
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());

        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String s = br.readLine().trim();

            int count = 1;
            char first = s.charAt(0);
            for (int i = 1; i < n; i++) {
                if (s.charAt(i) == first) {
                    count++;
                } else {
                    break;
                }
            }
            sb.append(count).append('\n');
        }
        System.out.print(sb.toString());
    }
}
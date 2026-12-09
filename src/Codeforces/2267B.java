import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;

        int t = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();
        StringTokenizer st = null;

        while (t-- > 0) {
            while (st == null || !st.hasMoreTokens()) {
                line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
            }
            int n = Integer.parseInt(st.nextToken());

            // TreeMap with reverseOrder keeps keys sorted in descending order
            TreeMap<Integer, Integer> freq = new TreeMap<>(Collections.reverseOrder());
            for (int i = 0; i < n; i++) {
                while (st == null || !st.hasMoreTokens()) {
                    st = new StringTokenizer(br.readLine());
                }
                int val = Integer.parseInt(st.nextToken());
                freq.put(val, freq.getOrDefault(val, 0) + 1);
            }

            int placed = 0;
            while (placed < n) {
                for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
                    int count = entry.getValue();
                    if (count > 0) {
                        out.append(entry.getKey()).append(placed + 1 == n ? "" : " ");
                        entry.setValue(count - 1);
                        placed++;
                    }
                }
            }
            out.append("\n");
        }
        System.out.print(out);
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            String p = sc.next();
            String q = sc.next();

            int[] freq = new int[26];

            // Count characters in numerator p
            for (int i = 0; i < n; i++) {
                freq[p.charAt(i) - 'a']++;
            }

            // Cancel out characters using denominator q
            for (int i = 0; i < m; i++) {
                freq[q.charAt(i) - 'a']--;
            }

            // Verify remaining numerator has strictly "six" and denominator is empty
            boolean possible = true;
            for (int i = 0; i < 26; i++) {
                char c = (char) ('a' + i);
                if (c == 's' || c == 'i' || c == 'x') {
                    if (freq[i] != 1) {
                        possible = false;
                        break;
                    }
                } else {
                    if (freq[i] != 0) {
                        possible = false;
                        break;
                    }
                }
            }

            System.out.println(possible ? "YES" : "NO");
        }
        sc.close();
    }
}
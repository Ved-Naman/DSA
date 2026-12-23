import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            List<Integer> idx = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if (arr[i] != i + 1) {
                    idx.add(i);
                }
            }

            for (int l = 0, r = idx.size() - 1; l < r; l++, r--) {
                int i = idx.get(l);
                int j = idx.get(r);
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }

            boolean sorted = true;
            for (int i = 0; i < n; i++) {
                if (arr[i] != i + 1) {
                    sorted = false;
                    break;
                }
            }

            System.out.println(sorted ? "YES" : "NO");
        }
    }
}
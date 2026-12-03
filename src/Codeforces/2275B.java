import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            boolean[] printed = new boolean[n + 1];
            Deque<Integer> stack = new ArrayDeque<>();

            for (int i = 1; i <= n; i++) {
                char cmd = s.charAt(i - 1);
                if (cmd == '1') {
                    stack.push(i);
                } else if (cmd == '2') {
                    if (!stack.isEmpty()) {
                        printed[stack.pop()] = true;
                    } else {
                        printed[i] = true;
                    }
                } else {
                    printed[i] = true;
                }
            }

            List<Integer> unprinted = new ArrayList<>();
            for (int doc = 1; doc <= n; doc++) {
                if (!printed[doc]) {
                    unprinted.add(doc);
                }
            }

            System.out.println(unprinted.size());
            for (int doc : unprinted) {
                System.out.print(doc + " ");
            }
            System.out.println();
        }
    }
}
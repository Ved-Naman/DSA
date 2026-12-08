import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();

            int k = sc.nextInt();
            int x = n-k+1;
            int ans = 2 * (k - 1) + (1 << x);
            System.out.println(ans);
        }
        sc.close();
    }
}
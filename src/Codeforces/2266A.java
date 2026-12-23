import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int k = Math.min(a,b);
            int s = Math.min(k,c);
            int ans = n-s;
            System.out.println(ans);
        }
    }
}
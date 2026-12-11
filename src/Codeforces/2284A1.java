import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int x = (n / 2) * (n - n / 2);
            System.out.println(x);
        }
        sc.close();
    }
}
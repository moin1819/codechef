
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            int zero = 0, one = 0;

            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '0') {
                    zero++;
                } else {
                    one++;
                }
            }

            int ans = Math.min(n, 2 * Math.min(zero, one) + 1);

            System.out.println(ans);
        }

        sc.close();
    }
}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        int k = sc.nextInt();

        int n = s.length();
        int len = n / k;
        int ans = 0;

        for (int i = 0; i < len; i++) {
            int a = 0, c = 0, g = 0, t = 0;

            for (int j = i; j < n; j += len) {
                char ch = s.charAt(j);

                if (ch == 'A') a++;
                else if (ch == 'C') c++;
                else if (ch == 'G') g++;
                else if (ch == 'T') t++;
            }

            int max = Math.max(Math.max(a, c), Math.max(g, t));

            ans += k - max;
        }

        System.out.println(ans);
    }
}
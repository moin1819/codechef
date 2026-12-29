
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        String s = sc.next();

        String[] p = {
            "abc", "acb", "bac",
            "bca", "cab", "cba"
        };

        int[][] pre = new int[6][n + 1];

        for (int j = 0; j < 6; j++) {
            for (int i = 1; i <= n; i++) {
                pre[j][i] = pre[j][i - 1];

                if (s.charAt(i - 1) != p[j].charAt((i - 1) % 3))
                    pre[j][i]++;
            }
        }

        while (m-- > 0) {
            int l = sc.nextInt();
            int r = sc.nextInt();

            int ans = n;

            for (int j = 0; j < 6; j++) {
                int count = pre[j][r] - pre[j][l - 1];
                ans = Math.min(ans, count);
            }

            System.out.println(ans);
        }

        sc.close();
    }
}

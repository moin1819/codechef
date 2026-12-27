
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();

            min = Math.min(min, a[i]);
            max = Math.max(max, a[i]);
        }

        int center = min + max;
        int ans = a[0];

        for (int i = 1; i < n; i++) {
            if (Math.abs(2 * a[i] - center) < Math.abs(2 * ans - center) ||
               (Math.abs(2 * a[i] - center) == Math.abs(2 * ans - center) && a[i] < ans)) {
                ans = a[i];
            }
        }

        System.out.println(ans);
        sc.close();
    }
}

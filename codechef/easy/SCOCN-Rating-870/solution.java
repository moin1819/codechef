
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int x = sc.nextInt();
        int count = 0, ans = -1;

        for (int i = 0; i < n; i++) {
            if (a[i] == x) {
                count++;

                if (count == 2) {
                    ans = i;
                    break;
                }
            }
        }
        if (ans != -1)
            System.out.println(ans);
        else if (count == 1)
            System.out.println(-2);
        else
            System.out.println(-1);

        sc.close();
    }
}

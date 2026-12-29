
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        String w = sc.next();

        int len = w.length();
        int first = (len + 1) / 2;
        int[] p = new int[len];

        for (int i = 0; i < first; i++) {
            p[i] = 2 * i;
        }

        for (int i = first; i < len; i++) {
            p[i] = 2 * (len - 1 - i) + 1;
        }

        int[] ans = new int[len];

        for (int i = 0; i < len; i++) {
            ans[i] = i;
        }

        while (n > 0) {
            if (n % 2 == 1) {
                for (int i = 0; i < len; i++) {
                    ans[i] = p[ans[i]];
                }
            }

            int[] temp = new int[len];

            for (int i = 0; i < len; i++) {
                temp[i] = p[p[i]];
            }

            p = temp;
            n /= 2;
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < len; i++) {
            result.append(w.charAt(ans[i]));
        }

        System.out.println(result);
        sc.close();
    }
}


import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            int zeros = 0;

            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '0') {
                    zeros++;
                }
            }

            int ones = n - zeros;

            for (int i = 0; i < zeros; i++) {
                System.out.print("0");
            }

            for (int i = 0; i < ones; i++) {
                System.out.print("1");
            }

            System.out.println();
        }

        sc.close();
    }
}

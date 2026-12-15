
import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            String s = sc.next();

            StringBuilder ans = new StringBuilder(s);

            if (ans.charAt(0) == '0') {
                ans.setCharAt(0, '1');
                k--;
            }

            while (k-- > 0) {
                ans.append('0');
            }

            System.out.println(ans);
        }

        sc.close();
    }
}


import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            long K = sc.nextLong();

            StringBuilder result = new StringBuilder();

            for (int i = 0; i < N; i++) {
                long D = sc.nextLong();

                if (D % K == 0) {
                    result.append('1');
                } else {
                    result.append('0');
                }
            }

            System.out.println(result);
        }

        sc.close();
    }
}

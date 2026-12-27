
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long x = 0, y = 0, time = 0, distance = 0;

        for (int i = 0; i < n; i++) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            long l = sc.nextLong();
            long r = sc.nextLong();

            long d = Math.abs(a - x) + Math.abs(b - y);

            time += d;
            distance += d;

            time = Math.max(time, l);

            if (time > r) {
                System.out.println(-1);
                return;
            }

            x = a;
            y = b;
        }
        distance += Math.abs(x) + Math.abs(y);
        System.out.println(distance);
        sc.close();
    }
}

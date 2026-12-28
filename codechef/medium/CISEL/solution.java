import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        int m = sc.nextInt();

        HashMap<Long, Integer> map = new HashMap<>();

        for (int i = 0; i < m; i++) {
            long r = sc.nextLong();
            int s = sc.nextInt();

            map.put(r, map.getOrDefault(r, 0) | (1 << s));
        }

        long ans = 2 * (n - map.size());

        for (int mask : map.values()) {

            boolean left = (mask & 60) == 0;
            boolean middle = (mask & 240) == 0;
            boolean right = (mask & 960) == 0;

            if (left && right) {
                ans += 2;
            } 
            else if (left || middle || right) {
                ans++;
            }
        }

        System.out.println(ans);
    }
}

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        HashMap<Integer, Integer> map = new HashMap<>();
        int max = 0;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();

            int key = a[i] - 2 * Math.min(i, n - 1 - i);

            int count = map.getOrDefault(key, 0) + 1;
            map.put(key, count);

            max = Math.max(max, count);
        }

        System.out.println(n - max);

        sc.close();
    }
}

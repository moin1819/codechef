import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            boolean[] inside = new boolean[n + 1];
            int count = 0, max = 0;

            for (int i = 0; i < n; i++) {
                int id = sc.nextInt();

                if (inside[id]) {
                    count--;
                    inside[id] = false;
                } else {
                    count++;
                    inside[id] = true;
                }

                max = Math.max(max, count);
            }

            System.out.println(max);
        }
        sc.close();
    }
}
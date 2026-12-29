
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int L = sc.nextInt();
        int N = sc.nextInt();
        int D = sc.nextInt();
        int K = sc.nextInt();

        int[] p = new int[N];
        int[] s = new int[N];
        boolean[] alive = new boolean[N];
        boolean[] active = new boolean[D];

        for (int i = 0; i < N; i++)
            p[i] = sc.nextInt();

        for (int i = 0; i < N; i++) {
            s[i] = sc.nextInt();
            alive[i] = true;
        }

        int[] dock = new int[D];

        for (int i = 0; i < D; i++) {
            dock[i] = sc.nextInt();
            active[i] = true;
        }

        StringBuilder ans = new StringBuilder();

        for (int round = 0; round < K; round++) {
            int remove = sc.nextInt();

            for (int i = 0; i < D; i++) {
                if (dock[i] == remove) {
                    active[i] = false;
                    break;
                }
            }

            for (int i = 0; i < N; i++) {
                if (!alive[i])
                    continue;

                int minDist = L;
                int nearest = -1;

                for (int j = 0; j < D; j++) {
                    if (!active[j])
                        continue;

                    int diff = Math.abs(p[i] - dock[j]);
                    int dist = Math.min(diff, L - diff);

                    if (dist < minDist ||
                       (dist == minDist && dock[j] < nearest)) {
                        minDist = dist;
                        nearest = dock[j];
                    }
                }

                if (s[i] < minDist) {
                    alive[i] = false;

                    if (ans.length() > 0)
                        ans.append(" ");

                    ans.append(i);
                } else {
                    s[i] -= minDist;
                    p[i] = nearest;
                }
            }
        }

        System.out.println(ans.length() == 0 ? "-1" : ans);
        sc.close();
    }
}

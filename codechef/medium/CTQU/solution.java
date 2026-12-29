
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();
        int f = sc.nextInt();

        int[][] dist = new int[64][64];
        for (int[] row : dist)
            Arrays.fill(row, -1);

        int rook = (a - 1) * 8 + b - 1;
        int bishop = (c - 1) * 8 + d - 1;
        int queen = (e - 1) * 8 + f - 1;

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{rook, bishop});
        dist[rook][bishop] = 0;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        int[] br = {-1, -1, 1, 1};
        int[] bc = {-1, 1, -1, 1};

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            int r = cur[0];
            int bpos = cur[1];
            int steps = dist[r][bpos];

            if (r == queen || bpos == queen) {
                System.out.println(steps);
                return;
            }

            int rr = r / 8, rc = r % 8;
            int xr = bpos / 8, xc = bpos % 8;

            // Move rook
            for (int k = 0; k < 4; k++) {
                for (int j = 1; j < 8; j++) {
                    int nr = rr + dr[k] * j;
                    int nc = rc + dc[k] * j;

                    if (nr < 0 || nr >= 8 || nc < 0 || nc >= 8)
                        break;

                    int next = nr * 8 + nc;

                    if (next == bpos)
                        break;

                    if (next == queen) {
                        System.out.println(steps + 1);
                        return;
                    }

                    if (dist[next][bpos] == -1) {
                        dist[next][bpos] = steps + 1;
                        q.add(new int[]{next, bpos});
                    }
                }
            }

            // Move bishop
            for (int k = 0; k < 4; k++) {
                for (int j = 1; j < 8; j++) {
                    int nr = xr + br[k] * j;
                    int nc = xc + bc[k] * j;

                    if (nr < 0 || nr >= 8 || nc < 0 || nc >= 8)
                        break;

                    int next = nr * 8 + nc;

                    if (next == r)
                        break;

                    if (next == queen) {
                        System.out.println(steps + 1);
                        return;
                    }

                    if (dist[r][next] == -1) {
                        dist[r][next] = steps + 1;
                        q.add(new int[]{r, next});
                    }
                }
            }
        }
    }
}

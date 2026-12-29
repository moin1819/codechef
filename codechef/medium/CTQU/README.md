# CTQU

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Capture the Queen

A white rook, a white bishop, and a black queen are placed on a **1-indexed $8 \times 8$ chessboard**.

The rook is at $(a,b)$, the bishop is at $(c,d)$, and the queen is at $(e,f)$.

The queen remains fixed. On each move, you may move either the rook or the bishop according to standard chess rules. The rook moves any number of squares horizontally or vertically, while the bishop moves any number of squares diagonally.

All moves must remain within the **$8 \times 8$ chessboard**. Neither piece may move to or pass through a position outside the board.

While moving, the rook and bishop **cannot pass through a square occupied by the other white piece**.

For example, if the rook is at `(1,1)`, the bishop is at `(1,3)`, and the queen is at `(1,5)`, the rook cannot capture the queen in one move because the bishop blocks its path.

The queen is captured when either white piece reaches $(e,f)$.

Find the **minimum number of moves required to capture the queen**.

### Input Format

The first line contains six space-separated integers $a$, $b$, $c$, $d$, $e$, and $f$, representing the positions of the rook, bishop, and queen respectively.

### Output Format

Print a single integer — the minimum number of moves required to capture the queen.

### Constraints
- $1 \le a,b,c,d,e,f \le 8$
- All three pieces occupy distinct squares.
### Sample 1:
Input
Output
```
1 1 8 8 2 3
```
```
2
```
### Explanation:

The queen cannot be captured in a single move.

The rook can move as:

`(1,1)` $\rightarrow$ `(1,3)` $\rightarrow$ `(2,3)`

Therefore, the minimum number of moves required is **2**.

### Sample 2:
Input
Output
```
5 3 3 4 5 2
```
```
1
```
### Explanation:

The rook and the queen are on the same row, and there is no piece blocking the path between them.

The rook can move directly from `(5,3)` to `(5,2)` and capture the queen.

Therefore, the minimum number of moves required is **1**.

## Solution

**Language:** Java  
**Runtime:** 0.11 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T09:14:33.578Z  

```java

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

```

---

[View on CodeChef](https://www.codechef.com/problems/CTQU)
# CRDCG

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Circular Docking

You are given a circular track of length $L$, with $N$ vehicles and $D$ docking stations.

Vehicles are assigned **IDs from $0$ to $N-1$**. Vehicle $i$ starts at position $P_i$ and has stamina $S_i$.

The competition lasts for $K$ rounds. At the beginning of each round, one docking station is removed permanently.

After the removal, every active vehicle must move to the **nearest remaining docking station**. A vehicle may move either clockwise or counterclockwise.

For two positions $x$ and $y$, their distance on the circular track is:

$\min(|x-y|,\ L-|x-y|)$

Moving one unit of distance consumes one unit of stamina.

If a vehicle does not have enough stamina to reach its nearest docking station, it is **eliminated**. Otherwise, it moves to that station and its stamina decreases by the distance travelled.

If two docking stations are equally close to a vehicle, the station with the **smaller position** is chosen.

Find the **order in which the vehicles are eliminated**.

### Input Format
- The first line contains four integers $L$, $N$, $D$, and $K$.
- The second line contains $N$ space-separated integers $P_0,P_1,\ldots,P_{N-1}$ — the initial positions of the vehicles.
- The third line contains $N$ space-separated integers $S_0,S_1,\ldots,S_{N-1}$ — the initial stamina values of the vehicles.
- The fourth line contains $D$ distinct space-separated integers representing the docking station positions.
- Each of the next $K$ lines contains one integer — the position of the docking station removed in that round.
### Output Format

Print the **space-separated IDs** of the vehicles in the order in which they are eliminated.

If multiple vehicles are eliminated in the same round, print their IDs in increasing order.

If no vehicle is eliminated during any round, print `-1`.

### Constraints
- $2 \le L \le 10^6$
- $1 \le N \le 200$
- $2 \le D \le 200$
- $1 \le K \lt D$
- $0 \le P_i \lt L$
- $0 \le S_i \le 10^6$
- All docking station positions are distinct.
- Every docking station removed in a round is present at the beginning of that round.
### Sample 1:
Input
Output
```
20 3 3 2
1 9 13
5 4 4
0 7 14
7
14
```
```
1 2
```
### Explanation:

Initially, the docking stations are at positions `0`, `7`, and `14`.

After removing `7`, vehicle `1` needs $5$ stamina to reach its nearest docking station but has only $4$, so it is eliminated.

Vehicles `0` and `2` reach positions `0` and `14`.

After removing `14`, vehicle `2` needs $6$ stamina to reach position `0`, but only $3$ stamina remains.

Therefore, the elimination order is `1 2`.

### Sample 2:
Input
Output
```
30 4 4 2
1 9 17 25
6 4 7 3
0 8 18 26
8
26
```
```
1 3
```
### Explanation:

Initially, the docking stations are at positions `0`, `8`, `18`, and `26`.

In the first round, station `8` is removed. Vehicle `1` needs $9$ stamina to reach its nearest remaining station but has only $4$, so it is eliminated.

The other vehicles successfully reach their nearest stations.

In the second round, station `26` is removed. Vehicle `3`, currently at position `26`, needs $4$ stamina to reach station `0`, but it has only $2$ stamina remaining, so it is eliminated.

Therefore, the elimination order is `1 3`.

## Solution

**Language:** Java  
**Runtime:** 0.19 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T09:14:46.557Z  

```java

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

```

---

[View on CodeChef](https://www.codechef.com/problems/CRDCG)
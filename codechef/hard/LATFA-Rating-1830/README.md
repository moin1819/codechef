# LATFA - Rating 1830

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

### Last Ant to Fall

There are $N$ ants moving on a rod of length $N+1$. The two ends of the rod are at positions $0$ and $N+1$.

The ants are numbered from $1$ to $N$, and ant $i$ initially stands at position $i$. Every ant moves at a speed of **1 unit per second**, either to the left or to the right.

The initial direction of each ant is given by $D_i$, where `-1` represents movement to the left and `1` represents movement to the right.

Whenever two ants collide, **both ants reverse their directions** and continue moving. An ant falls off the rod when it reaches either end.

Find the **index of the last ant to fall off the rod**.

If multiple ants fall off at the same final time, print the **smallest index** among them.

### Input Format
- The first line contains an integer $N$ — the number of ants.
- The second line contains $N$ space-separated integers $D_1,D_2,\ldots,D_N$, representing their initial directions.
### Output Format
- Print a single integer — the index of the last ant to fall off the rod.
- If multiple ants fall off at the same final time, print the smallest index among them.
### Constraints
- $1 \le N \le 1000$
- $D_i \in \{-1,1\}$
### Sample 1:
Input
Output
```
2
1 1
```
```
1
```
### Explanation:

Both ants move towards the right end of the rod.

Ant `2` falls off first, while ant `1` takes longer to reach the end.

Therefore, ant `1` is the last to fall.

### Sample 2:
Input
Output
```
3
1 -1 -1
```
```
2
```
### Explanation:

The ants reverse their directions whenever they collide.

Ants `2` and `3` are the last to fall, and they fall at the same time. Since ant `2` has the smaller index, the answer is `2`.

## Solution

**Language:** Java  
**Runtime:** 0.14 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T07:57:32.898Z  

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] d = new int[n];

        for (int i = 0; i < n; i++) {
            d[i] = sc.nextInt();
        }

        int[] time = new int[n];
        int[] side = new int[n];

        for (int i = 0; i < n; i++) {
            if (d[i] == -1) {
                time[i] = i + 1;
                side[i] = -1;
            } else {
                time[i] = n - i;
                side[i] = 1;
            }
        }

        int[] result = new int[n];

        int left = 1;
        int right = n;
        int count = 0;

        // Process ants in order of falling time
        while (count < n) {
            int minTime = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (time[i] > 0 && time[i] < minTime) {
                    minTime = time[i];
                }
            }

            // Process all falls at the same time
            for (int i = 0; i < n; i++) {
                if (time[i] == minTime && side[i] == -1) {
                    result[i] = left++;
                    count++;
                    time[i] = 0;
                }
            }

            for (int i = 0; i < n; i++) {
                if (time[i] == minTime && side[i] == 1) {
                    result[i] = right--;
                    count++;
                    time[i] = 0;
                }
            }
        }

        int maxTime = 0;
        int answer = n + 1;

        for (int i = 0; i < n; i++) {
            int fallTime = (d[i] == -1) ? i + 1 : n - i;

            if (fallTime > maxTime) {
                maxTime = fallTime;
                answer = result[i];
            } else if (fallTime == maxTime) {
                answer = Math.min(answer, result[i]);
            }
        }

        System.out.println(answer);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/LATFA)
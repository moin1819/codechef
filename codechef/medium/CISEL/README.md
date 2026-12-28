# CISEL

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Cinema Seat Allocation

A cinema has $N$ rows, numbered from $1$ to $N$. Each row contains exactly $10$ seats, numbered from $1$ to $10$.

Some of the seats have already been reserved. You now want to seat as many **groups of four people** as possible.

All four members of a group must sit in the **same row**. The cinema has aisles between seats `3` and `4`, and between seats `7` and `8`. A group may sit across an aisle only when exactly two members are seated on each side of it.

Therefore, within a row, a group of four can occupy one of the following seat ranges:

`2 3 4 5`, `4 5 6 7`, or `6 7 8 9`.

A group can use a range only if none of its four seats are already reserved. Different groups cannot occupy the same seat.

Given M reserved seats, find the **maximum number** of four-person groups that can be seated in the cinema.

### Input Format

The first line contains two space-separated integers N and M — the number of rows and the number of reserved seats.

Each of the next $M$ lines contains two space-separated integers $R$ and $S$, indicating that seat $S$ in row $R$ is already reserved.

### Output Format

Print a single integer — the maximum number of four-person groups that can be seated.

### Constraints
- $1 \le N \le 10^9$
- $1 \le M \le \min(10N,10^4)$
- $1 \le R \le N$
- $1 \le S \le 10$
- All reserved seats are distinct.
### Sample 1:
Input
Output
```
3 6
1 2
1 3
1 8
2 6
3 1
3 10
```
```
4
```
### Explanation:

In row $1$, one group can occupy seats `4 5 6 7`.

In row $2$, one group can occupy seats `2 3 4 5`.

In row $3$, seats `1` and `10` are reserved, so two groups can occupy `2 3 4 5` and `6 7 8 9`.

Hence, the maximum number of groups is $1+1+2=4$.

### Sample 2:
Input
Output
```
2 3
2 1
1 8
2 6
```
```
2
```
### Explanation:

Each row can accommodate exactly one four-person group.

Therefore, the maximum number of groups is `2`.

## Solution

**Language:** Java  
**Runtime:** 0.22 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T12:56:56.828Z  

```java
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
```

---

[View on CodeChef](https://www.codechef.com/problems/CISEL)
# DOSTM

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Double-Step Mountain

You are given an array $A$ of $N$ integers.

An array is called a **double-step mountain** if it is symmetric and, while moving from either end toward the middle, each next element is exactly $2$ greater than the previous one.

For example, `[1, 3, 5, 3, 1]` and `[6, 8, 10, 10, 8, 6]` are double-step mountains, while `[1, 3, 6, 3, 1]` is not.

You may change any element of the array to any integer, including $0$ or a negative value.

Find the **minimum** number of elements that must be changed so that the array becomes a double-step mountain.

### Input Format
- The first line contains an integer $N$.
- The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$.
### Output Format
- Print the minimum number of elements that must be changed.
### Constraints
- $1 \le N \le 10^5$
- $1 \le A_i \le 10^6$
### Sample 1:
Input
Output
```
5
1 3 5 4 1
```
```
1
```
### Explanation:

The array can be changed to `[1, 3, 5, 3, 1]` by changing only `4` to `3`.

Therefore, the minimum number of changes is `1`.

### Sample 2:
Input
Output
```
6
10 12 14 14 12 10
```
```
0
```
### Explanation:

The array already forms a double-step mountain, so no changes are required.

## Solution

**Language:** Java  
**Runtime:** 0.62 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T09:09:22.761Z  

```java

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

```

---

[View on CodeChef](https://www.codechef.com/problems/DOSTM)
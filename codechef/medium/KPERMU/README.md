# KPERMU

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### K-th Permutation

You are given two integers $N$ and $K$.

Consider all permutations of the numbers from $1$ to $N$, arranged in **lexicographical order**. There are exactly $N!$ such permutations.

For example, when $N=3$, the permutations are:

`123`, `132`, `213`, `231`, `312`, `321`

Here, `123` is the first permutation, `132` is the second, and so on.

Find the **$K$-th permutation** in this ordering.

### Input Format
- The first line contains an integer $N$.
- The second line contains an integer $K$ — the **1-based position** of the required permutation.
### Output Format
- Print the $K$-th permutation of the numbers from $1$ to $N$.
### Constraints
- $1 \le N \le 9$
- $1 \le K \le N!$
### Sample 1:
Input
Output
```
3
4
```
```
231
```
### Explanation:

For $N=3$, the permutations in lexicographical order are:

`123`, `132`, `213`, `231`, `312`, `321`

The $4$-th permutation is `231`.

### Sample 2:
Input
Output
```
4
9
```
```
2314
```
### Explanation:

The $9$-th permutation of `1, 2, 3, 4` in lexicographical order is `2314`.

## Solution

**Language:** Java  
**Runtime:** 0.10 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T09:17:01.033Z  

```java

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        List<Integer> list = new ArrayList<>();

        for (int i = 1; i <= n; i++)
            list.add(i);

        k--;

        StringBuilder ans = new StringBuilder();

        for (int i = n; i >= 1; i--) {
            int fact = 1;

            for (int j = 1; j < i; j++)
                fact *= j;

            int index = k / fact;

            ans.append(list.get(index));
            list.remove(index);

            k %= fact;
        }

        System.out.println(ans);
        sc.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/KPERMU)
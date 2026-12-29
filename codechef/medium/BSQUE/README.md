# BSQUE

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Beautiful Substring Queries

A string is called **beautiful** if it contains no palindromic substring of length at least $2$.

A palindrome is a string that reads the same from left to right and from right to left. For example, `a`, `bab`, and `acca` are palindromes, while `ab` and `abc` are not.

You are given a string $S$ of length $N$ consisting only of the characters `a`, `b`, and `c`.

In one operation, you may choose any position in a string and replace its character with any of `a`, `b`, or `c`.

You are also given $M$ queries. For each query $(L,R)$, consider the substring $S[L \ldots R]$ and find the **minimum number of character replacements** required to make that substring beautiful.

Each query is **independent**. Any replacements considered for one query do not modify the original string $S$ or affect any other query.

### Input Format

The first line contains two integers $N$ and $M$ — the length of the string and the number of queries.

The second line contains the string $S$ of length $N$.

Each of the next $M$ lines contains two integers $L$ and $R$, representing the **1-based inclusive range** of a query.

### Output Format

For each query, print a single integer — the minimum number of replacements required to make $S[L \ldots R]$ beautiful.

Print the answer for each query on a separate line.

### Constraints
- $1 \le N,M \le 2 \times 10^5$
- $S$ consists only of `a`, `b`, and `c`
- $1 \le L \le R \le N$
### Sample 1:
Input
Output
```
5 4
baacb
1 3
1 5
4 5
2 3
```
```
1
2
0
1
```
### Explanation:

For the first query, the substring is `baa`. Changing it to `bac` requires **1 replacement**, and the resulting string is beautiful.

For the second query, the substring is `baacb`. It can be changed to `cbacb` using **2 replacements**.

For the third query, the substring is `cb`, which is already beautiful, so the answer is `0`.

For the fourth query, the substring is `aa`. Changing either character makes it beautiful, so the minimum number of replacements is `1`.

## Solution

**Language:** Java  
**Runtime:** 1.79 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T09:19:55.419Z  

```java

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        String s = sc.next();

        String[] p = {
            "abc", "acb", "bac",
            "bca", "cab", "cba"
        };

        int[][] pre = new int[6][n + 1];

        for (int j = 0; j < 6; j++) {
            for (int i = 1; i <= n; i++) {
                pre[j][i] = pre[j][i - 1];

                if (s.charAt(i - 1) != p[j].charAt((i - 1) % 3))
                    pre[j][i]++;
            }
        }

        while (m-- > 0) {
            int l = sc.nextInt();
            int r = sc.nextInt();

            int ans = n;

            for (int j = 0; j < 6; j++) {
                int count = pre[j][r] - pre[j][l - 1];
                ans = Math.min(ans, count);
            }

            System.out.println(ans);
        }

        sc.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/BSQUE)
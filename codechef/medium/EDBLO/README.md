# EDBLO

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Equal DNA Blocks

You are given a DNA sequence $S$ of length $N$, consisting only of the characters `A`, `C`, `G`, and `T`.

The sequence is divided into $K$ **contiguous blocks of equal length**. It is guaranteed that $N$ is divisible by $K$.

You may mutate any character of $S$ into any other DNA character. Each changed character counts as one mutation.

Find the **minimum number of mutations** required so that all $K$ blocks become identical.

For example, if $S=$ `ACGTACGT` and $K=2$, the blocks are `ACGT` and `ACGT`, which are already identical.

### Input Format
- The first line contains the string $S$.
- The second line contains an integer $K$ — the number of equal-length blocks.
### Output Format
- Print a single integer — the minimum number of mutations required to make all $K$ blocks identical.
### Constraints
- $1 \le |S| \le 2 \times 10^5$
- $1 \le K \le |S|$
- $|S|$ is divisible by $K$
- $S$ consists only of `A`, `C`, `G`, and `T`
### Sample 1:
Input
Output
```
ACGTACGT
2
```
```
0
```
### Explanation:

The sequence is divided into:

`ACGT` and `ACGT`

Both blocks are already identical, so no mutations are required.

### Sample 2:
Input
Output
```
AACCGGTT
4
```
```
6
```
### Explanation:

The four blocks are:

`AA`, `CC`, `GG`, `TT`

At each position, all four characters are different. Keeping any one of them requires changing the other three.

Thus, $3$ mutations are needed for each of the two positions, giving a total of **6** mutations.

## Solution

**Language:** Java  
**Runtime:** 0.17 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T07:55:26.729Z  

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        int k = sc.nextInt();

        int n = s.length();
        int len = n / k;
        int ans = 0;

        for (int i = 0; i < len; i++) {
            int a = 0, c = 0, g = 0, t = 0;

            for (int j = i; j < n; j += len) {
                char ch = s.charAt(j);

                if (ch == 'A') a++;
                else if (ch == 'C') c++;
                else if (ch == 'G') g++;
                else if (ch == 'T') t++;
            }

            int max = Math.max(Math.max(a, c), Math.max(g, t));

            ans += k - max;
        }

        System.out.println(ans);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/EDBLO)
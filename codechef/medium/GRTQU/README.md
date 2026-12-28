# GRTQU

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Group the Queue

You are given a string $S$ consisting of lowercase English letters. Each character represents a person standing in a queue, and all occurrences of the same character belong to the **same group**.

All members of a group must stand together. The order of the groups is determined by the position where each group **first appears in the original queue**.

For example, in `abcaaubcc`, the first occurrences of the distinct groups appear in the order:

`a` $\rightarrow$ `b` $\rightarrow$ `c` $\rightarrow$ `u`

Therefore, all `a`s come first, followed by all `b`s, then all `c`s, and finally all `u`s.

The resulting queue is:

`aaabbcccu`

Rearrange the given queue according to this rule and print the final order.

### Input Format

The first line contains the string $S$ representing the queue.

### Output Format

Print the rearranged queue after placing all members of each group together.

### Constraints
- $1 \le |S| \le 100$
- $S$ consists only of lowercase English letters.
### Sample 1:
Input
Output
```
abcaaubcc
```
```
aaabbcccu
```
### Explanation:

The distinct groups first appear in the order `a`, `b`, `c`, `u`.

Their frequencies are `3`, `2`, `3`, and `1` respectively.

Therefore, the rearranged queue is `aaabbcccu`.

### Sample 2:
Input
Output
```
zaynzaakony
```
```
zzaaayynnko
```
### Explanation:

The distinct groups first appear in the order:

`z` $\rightarrow$ `a` $\rightarrow$ `y` $\rightarrow$ `n` $\rightarrow$ `k` $\rightarrow$ `o`

Grouping all occurrences of each character in this order gives:

`zzaaayynnko`

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T12:52:17.044Z  

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        int[] count = new int[26];
        boolean[] visited = new boolean[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }

        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';

            if (!visited[index]) {
                for (int j = 0; j < count[index]; j++) {
                    ans.append(s.charAt(i));
                }

                visited[index] = true;
            }
        }

        System.out.println(ans);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/GRTQU)
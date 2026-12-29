# OGWOR

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Original Word

A word changes every time a **blink** occurs.

During a blink, the word is divided into two halves. If its length is odd, the **second half contains one fewer character** than the first.

The characters of the second half are then taken **from right to left** and placed between consecutive characters of the first half.

For example, `abcdef` is divided into `abc` and `def`, and after one blink it becomes:

`abcdef` $\rightarrow$ `afbecd`

Similarly, another blink changes it to:

`afbecd` $\rightarrow$ `adfcbe`

You are given the number of blinks $N$ and the word $W$ visible after those $N$ blinks.

Find the **original word** before any blink occurred.

### Input Format
- The first line contains an integer $N$ — the number of blinks.
- The second line contains the string $W$.
### Output Format
- Print the original word before the $N$ blinks.
### Constraints
- $1 \le N \le 10^9$
- $3 \le |W| \le 10^3$
- $W$ consists only of lowercase English letters.
### Sample 1:
Input
Output
```
2
adfcbe
```
```
abcdef
```
### Explanation:

Starting with `abcdef`:

`abcdef` $\rightarrow$ `afbecd` $\rightarrow$ `adfcbe`

Therefore, the original word is `abcdef`.

### Sample 2:
Input
Output
```
7
aaaaaa
```
```
aaaaaa
```
### Explanation:

The word consists only of the character `a`.

After every blink, the positions of the characters may change, but the word still remains `aaaaaa`.

Therefore, even after $7$ blinks, the original word is also `aaaaaa`.

## Solution

**Language:** Java  
**Runtime:** 0.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T09:12:32.953Z  

```java

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        String w = sc.next();

        int len = w.length();
        int first = (len + 1) / 2;
        int[] p = new int[len];

        for (int i = 0; i < first; i++) {
            p[i] = 2 * i;
        }

        for (int i = first; i < len; i++) {
            p[i] = 2 * (len - 1 - i) + 1;
        }

        int[] ans = new int[len];

        for (int i = 0; i < len; i++) {
            ans[i] = i;
        }

        while (n > 0) {
            if (n % 2 == 1) {
                for (int i = 0; i < len; i++) {
                    ans[i] = p[ans[i]];
                }
            }

            int[] temp = new int[len];

            for (int i = 0; i < len; i++) {
                temp[i] = p[p[i]];
            }

            p = temp;
            n /= 2;
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < len; i++) {
            result.append(w.charAt(ans[i]));
        }

        System.out.println(result);
        sc.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/OGWOR)
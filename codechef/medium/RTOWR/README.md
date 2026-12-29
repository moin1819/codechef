# RTOWR

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Recover the Original Word

A word changes every time a **blink** occurs.

During a blink, the word is divided into two parts. The first part contains the first $\lceil |W|/2 \rceil$ characters, while the second part contains the remaining characters.

The characters of the second part are taken **from right to left** and inserted between consecutive characters of the first part.

For example:

`abcdef` $\rightarrow$ `afbecd`

Here, `abcdef` is divided into `abc` and `def`. Reading the second part backwards and interleaving it with the first gives `afbecd`.

If another blink occurs:

`afbecd` $\rightarrow$ `adfcbe`

You are given an integer $N$ and the word $W$ visible after exactly $N$ blinks.

Find the **original word before any blink occurred**.

### Input Format

The first line contains an integer $N$ — the number of blinks. The second line contains the word W

### Output Format

Print the original word before any blink occurred.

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

Starting with `abcdef`, the word changes after each blink as follows:

`abcdef` $\rightarrow$ `afbecd` $\rightarrow$ `adfcbe`

After exactly $2$ blinks, the visible word is `adfcbe`.

Therefore, the original word is `abcdef`.

### Sample 2:
Input
Output
```
2
saamr
```
```
srama
```
### Explanation:

Starting with `srama`, the word changes as follows:

`srama` $\rightarrow$ `sarma` $\rightarrow$ `saamr`

After exactly $2$ blinks, the visible word is `saamr`.

Therefore, the original word is `srama`.

## Solution

**Language:** Java  
**Runtime:** 0.03 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T09:18:20.839Z  

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line1 = br.readLine();
        if (line1 == null) return;
        long N = Long.parseLong(line1.trim());
        String W = br.readLine();
        if (W == null) return;
        W = W.trim();
        int L = W.length();
        int k = L / 2;
        int[] P = new int[L];
        if (L % 2 == 0) {
            for (int p = 0; p < k; p++) {
                P[p] = 2 * p;
            }
            for (int p = k; p < L; p++) {
                int q = p - k;
                P[p] = 2 * (k - 1 - q) + 1;
            }
        } else {
            for (int p = 0; p <= k; p++) {
                P[p] = 2 * p;
            }
            for (int p = k + 1; p < L; p++) {
                int q = p - (k + 1);
                P[p] = 2 * (k - 1 - q) + 1;
            }
        }
        
        boolean[] visited = new boolean[L];
        char[] W_orig = new char[L];
        
        // Find cycles to jump N steps in O(L) time
        for (int i = 0; i < L; i++) {
            if (!visited[i]) {
                ArrayList<Integer> cycle = new ArrayList<>();
                int curr = i;
                while (!visited[curr]) {
                    visited[curr] = true;
                    cycle.add(curr);
                    curr = P[curr];
                }
                
                int C = cycle.size();
                int steps = (int)(N % C);
                for (int j = 0; j < C; j++) {
                    int targetIdx = cycle.get((j + steps) % C);
                    W_orig[cycle.get(j)] = W.charAt(targetIdx);
                }
            }
        }
        
        System.out.println(new String(W_orig));
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/RTOWR)
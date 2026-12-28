# UNANO

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Unambiguous Notes

You are given a string $S$ consisting only of the characters `v` and `w`.

When written without spaces, a `w` looks identical to two consecutive `v` characters, `vv`. Because of this:

- an unmarked `w` may be mistaken for `vv`;
- two consecutive unmarked `v`s may be mistaken for a `w`.

You may **underline individual characters** of $S$. An underlined character can no longer be confused with any other representation.

For example, in `vv`, underlining either one of the two `v`s is enough to distinguish them from a single `w`.

Find the **minimum number of characters that must be underlined** so that the entire string can be read without any ambiguity.

### Input Format

The first line contains the string $S$.

### Output Format

Print a single integer — the minimum number of characters that must be underlined.

### Constraints
- $1 \le |S| \le 100$
- $S$ consists only of lowercase letters `v` and `w`.
### Sample 1:
Input
Output
```
vv
```
```
1
```
### Explanation:

The two consecutive `v`s can be mistaken for a `w`.

Underlining either one of them removes the ambiguity, so the minimum number of underlined characters is `1`.

### Sample 2:
Input
Output
```
vwvvwv
```
```
3
```
### Explanation:

Both occurrences of `w` must be distinguished from `vv`.

There is also a pair of consecutive `v`s in the middle, which could be mistaken for a `w`. Underlining either one of these two `v`s removes that ambiguity.

Thus, at least **3 characters** must be underlined.

## Solution

**Language:** Java  
**Runtime:** 0.03 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T12:53:26.123Z  

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        if (s == null) return;
        s = s.trim();
        
        int ans = 0;
        int count = 0;
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'w') {
                ans++; // Every 'w' must be underlined
                ans += count / 2; // Account for any accumulated 'v' pairs before this 'w'
                count = 0; // Reset the 'v' counter because 'w' breaks the sequence
            } else {
                count++;
            }
        }
        ans += count / 2;
        
        System.out.println(ans);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/UNANO)
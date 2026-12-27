# WDPS - Rating 870

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Weighted Digit Power Sum

You are given a non-negative integer $N$.

Consider its digits from **left to right**, with positions starting from $1$. If the digit at position $i$ is $d_i$, its contribution is obtained by raising $d_i$ to the power $i$ and multiplying the result by $i$.

The **weighted digit power sum** is the sum of the contributions of all digits.

For example, for `321`:

`3^1 × 1 + 2^2 × 2 + 1^3 × 3 = 3 + 8 + 3 = 14`

Find the **weighted digit power sum** of $N$.

### Input Format

The first line contains an integer $N$.

### Output Format

Print a single integer — the weighted digit power sum of $N$.

### Constraints
- $0 \le N \le 10^9$
### Sample 1:
Input
Output
```
321
```
```
14
```
### Explanation:

The digits are `3`, `2`, and `1`, at positions `1`, `2`, and `3` respectively.

`3^1 × 1 = 3` `2^2 × 2 = 8` `1^3 × 3 = 3`

Therefore, the weighted digit power sum is `3 + 8 + 3 = 14`.

### Sample 2:
Input
Output
```
245
```
```
409
```
### Explanation:

The contributions of the digits are:

`2^1 × 1 = 2` `4^2 × 2 = 32` `5^3 × 3 = 375`

Therefore, the weighted digit power sum is `2 + 32 + 375 = 409`.

## Solution

**Language:** Java  
**Runtime:** 0.03 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T17:15:46.132Z  

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        if (s == null) return;
        s = s.trim();
        
        long totalSum = 0;
        
        // Iterate through each digit from left to right
        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            int pos = i + 1; // 1-based position
            
            // Calculate digit^pos
            long power = 1;
            for (int j = 0; j < pos; j++) {
                power *= digit;
            }
            
            // Add (digit^pos * pos) to the total sum
            totalSum += power * pos;
        }
        
        System.out.println(totalSum);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/WDPS)
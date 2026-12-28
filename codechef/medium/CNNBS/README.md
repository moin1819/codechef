# CNNBS

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Confusing Numbers

You are given a positive integer $N$.

When a number is rotated by $180^\circ$, only some digits still form valid digits:

`0` $\rightarrow$ `0`, `1` $\rightarrow$ `1`, `6` $\rightarrow$ `9`, `8` $\rightarrow$ `8`, `9` $\rightarrow$ `6`

The digits `2`, `3`, `4`, `5`, and `7` become invalid after rotation.

A number is called **confusing** if every digit remains valid after rotation and the resulting number is **different from the original number**.

For example, `16` becomes `91`, so `16` is confusing. On the other hand, `11` remains `11`, so it is not confusing.

Find the **number of confusing integers from $1$ to $N$**, inclusive.

### Input Format
- The first line contains an integer $N$.
### Output Format
- Print a single integer — the number of confusing integers from $1$ to $N$, inclusive.
### Constraints
- $1 \le N \le 10^3$
### Sample 1:
Input
Output
```
16
```
```
4
```
### Explanation:

The confusing numbers are `6`, `9`, `10`, and `16`.

`6` $\rightarrow$ `9` `9` $\rightarrow$ `6` `10` $\rightarrow$ `01`, which represents `1` `16` $\rightarrow$ `91`

Therefore, there are **4 confusing numbers** from $1$ to $16$.

### Sample 2:
Input
Output
```
69
```
```
10
```
### Explanation:

The confusing numbers from $1$ to $69$ are:

`6`, `9`, `10`, `16`, `18`, `19`, `60`, `61`, `66`, `68`

Each of these forms a **different valid number** after being rotated by $180^\circ$.

Therefore, there are **10 confusing numbers**, so the output is `10`.

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T07:51:59.422Z  

```java
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        for (int i = 1; i <= n; i++){
            int num = i;
            int rotated = 0;
            boolean valid = true;
            while (num > 0) {
                int digit = num % 10;
                if (digit == 2 || digit == 3 || digit == 4 ||
                    digit == 5 || digit == 7){
                    valid = false;
                    break;
                }
                int mapped = digit;
                if (digit == 6) mapped = 9;
                else if (digit == 9) mapped = 6;
                rotated = rotated * 10 + mapped;
                num /= 10;
            }
            if (valid && rotated != i){
                count++;
            }
        }
        System.out.println(count);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/CNNBS)
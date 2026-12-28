# SNPLS

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Stone Piles

You are given three piles containing $a$, $b$, and $c$ stones.

You may choose **one pile** and redistribute all of its stones between the other two piles. If the chosen pile contains $s$ stones, you may give any $k$ stones to one of the remaining piles and the other $s-k$ stones to the third pile, where $0 \le k \le s$.

After the redistribution, the chosen pile becomes empty.

Determine whether it is possible for the other two piles to contain exactly $x$ and $y$ stones, **in any order**.

### Input Format
- The first line contains five space-separated integers $a$, $b$, $c$, $x$, and $y$.
### Output Format
- Print `YES` if the required pile sizes can be obtained.
- Otherwise, print `NO`
### Constraints
- $1 \le a,b,c,x,y \le 700$
### Sample 1:
Input
Output
```
1 2 3 2 4
```
```
YES
```
### Explanation:

Choose the pile containing $1$ stone and move that stone to the pile containing $3$ stones.

The remaining two piles then contain $2$ and $4$ stones.

Therefore, the answer is `YES`.

### Sample 2:
Input
Output
```
3 2 5 6 5
```
```
NO
```
### Explanation:

It is not possible to redistribute one complete pile so that the other two piles contain $6$ and $5$ stones.

Therefore, the answer is `NO`.

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T07:53:50.285Z  

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int x = sc.nextInt();
        int y = sc.nextInt();

        if (a + b + c != x + y) {
            System.out.println("NO");
        }
        else if ((b <= x && c <= y) || (b <= y && c <= x) ||
                 (a <= x && c <= y) || (a <= y && c <= x) ||
                 (a <= x && b <= y) || (a <= y && b <= x)) {
            System.out.println("YES");
        }
        else {
            System.out.println("NO");
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/SNPLS)
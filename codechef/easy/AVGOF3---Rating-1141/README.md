# AVGOF3 - Rating 1141

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Average of Three

It is Chef's birthday. You know that Chef's favourite number is $X$. You also know that Chef loves averages. Therefore you decide it's best to gift Chef $3$ integers $A_1, A_2, A_3$, such that:

- The mean of $A_1, A_2$ and $A_3$ is $X$.
- $1 \le A_1, A_2, A_3 \le 1000$.
- $A_1, A_2$ and $A_3$ are distinct.

Output any suitable $A_1, A_2$ and $A_3$ which you could gift to Chef.

As a reminder, the mean of three numbers $P, Q, R$ is defined as: $mean(P, Q, R) = \dfrac{P + Q + R}{3}$.

For example, $mean(2, 3, 5) = \frac{2 + 3 + 5}{3} = \frac{10}{3} = 3.33\bar{3}$, $mean(2, 2, 5) = \frac{2 + 2 + 5}{3} = \frac{9}{3} = 3$.

### Input Format
- The first line of input contains a single integer $T$, denoting the number of test cases. The description of $T$ test cases follows.
- The first and only line of each test case contains one integer $X$ — Chef's favourite number.
### Output Format

For each test case, one line containing $3$ space-separated integers — $A_1, A_2$, and $A_3$, which satisfy the given conditions. If there are multiple possible answers you may output  **any**  of them.

It can be shown that an answer always exists, under the given constraints.

### Constraints
- $1 \leq T \leq 100$
- $2 \leq X \leq 100$
### Sample 1:
Input
Output

```
3
3
5
5

```

```
1 3 5
1 6 8
3 5 7

```

### Explanation:

 **Test Case $1$:**  $mean(1, 3, 5) = \frac{1 + 3 + 5}{3} = \frac{9}{3} = 3$

 **Test Case $2$:**  $mean(1, 6, 8) = \frac{1 + 6 + 8}{3} = \frac{15}{3} = 5$

 **Test Case $3$:**  $mean(3, 5, 7) = \frac{3 + 5 + 7}{3} = \frac{15}{3} = 5$

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T18:12:19.062Z  

```java
import java.util.Scanner;
class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int t = scanner.nextInt();
            while (t-- > 0) {
                int x = scanner.nextInt();
                System.out.println((x - 1) + " " + x + " " + (x + 1));
            }
        }
        scanner.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/AVGOF3)
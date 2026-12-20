# MINMXOR - Rating 1154

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Minimum XOR

You have $N$ integers - $A_1, A_2, \ldots, A_N$.

You have to make the Bitwise XOR of all the elements as minimum as possible.

You are allowed to remove at most one element. Note that this means that you can also choose to not remove any element.

What is the final minimum XOR that you can achieve after removing at most one element?

 **Note:** In most programming languages, the XOR of two variables x and y can be computed using x ^ y.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of two lines of input.
- The first line of each test case contains an integer $N$ — the number of elements.
- The next line contains $N$ space separated integers
### Output Format

For each test case, output on a new line the final minimum XOR of the elements.

### Constraints
- $1 \leq T \leq 10^5$
- $1 \leq N \leq 3 \cdot 10^5$
- $1 \leq A_i \leq 10^5$
- Sum of $N$ over all the testcases $\leq 3\cdot10^5$
### Sample 1:
Input
Output
```
3
4
2 4 3 6
2
4 4
5
1 3 5 17 9
```
```
0
0
14
```
### Explanation:

 **Testcase 1:** The bitwise XOR of all elements $\{2, 4, 3, 6\}$ is $3$. If we remove the element $3$, the total XOR of the remaining elements becomes $0$ which is minimum possible XOR.

 **Testcase 2:** The bitwise XOR of all elements $\{4, 4\}$ is $0$. This is already the minimum possible total XOR, and so we will not remove any element.

 **Testcase 3:** The bitwise XOR of all elements $\{1, 3, 5, 17, 9\}$ is $31$. If we remove the element $17$, the total XOR of the remaining elements becomes $14$ which is minimum possible XOR.

## Solution

**Language:** Java  
**Runtime:** 0.83 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T14:12:20.965Z  

```java
import java.util.Scanner;
class Codechef {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            int[] A = new int[N];
            int xor = 0;
            for (int i = 0; i < N; i++){
                A[i] = sc.nextInt();
                xor = xor ^ A[i];
            }
            int min = xor;
            for (int i = 0; i < N; i++){
                int result = xor ^ A[i];

                if (result < min){
                    min = result;
                }
            }
            System.out.println(min);
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/MINMXOR)
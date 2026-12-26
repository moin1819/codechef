# HOSTELROOM - Rating 1169

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Hostel Room

There are initially $X$ people in a room.

You are given an array $A$ of length $N$ which describes the following events:

- If $A_i \geq 0$, then $A_i$ people enter the room at $i$-th minute. For e.g. if $A_2 = 3$, then $3$ people enter the room at the $2$-nd minute.
- If $A_i \lt 0$, then $|A_i|$ people leave the room at $i$-th minute. Here $|A_i|$ denotes the absolute value of $A_i$. For e.g. if $A_4 = -2$, then $2$ people leave the room at the $4$-th minute.

Determine the maximum number of people in the room at any moment of time.

It is guaranteed in the input that at any moment of time, the number of people in the room does not become negative.

### Input Format
- The first line will contain $T$ - the number of test cases. Then the test cases follow.
- The first line of each test case consists of two integers $N$ and $X$ - the length of the array $A$ and the number of people in the room initially.
- The second line of each test case contains $N$ integers $A_1, A_2, A_3, \dots A_N$.
### Output Format

For each testcase, output the maximum number of people in the room at any point of time.

### Constraints
- $1 \leq T \leq 100$
- $1 \leq N \leq 100$
- $0 \leq X \leq 100$
- $-100 \leq A_i \leq 100$
### Sample 1:
Input
Output
```
3
5 8
0 3 3 -13 5
4 5
0 -2 2 3
3 5
-2 5 -2

```
```
14
8
8

```
### Explanation:

 **Test case-1:** In the $3$-rd minute, the room contains $8 + 0 + 3 + 3 = 14$ people which is the maximum number of people in the room at any point of time.

 **Test case-2:** In the $4$-th minute, the room contains $5 + 0 - 2 + 2 + 3 = 8$ people which is the maximum number of people in the room at any point of time.

 **Test case-3:** In the $2$-nd minute, the room contains $5 - 2 + 5 = 8$ people which is the maximum number of people in the room at any point of time.

## Solution

**Language:** Java  
**Runtime:** 0.19 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T04:47:02.967Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;
class Codechef{
    public static void main (String[] args) throws java.lang.Exception{
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            int x = scanner.nextInt();
            int maxPeople = x;
            int currentPeople = x;
            for (int i = 0; i < n; i++){
                int a = scanner.nextInt();
                currentPeople += a;
                if (currentPeople > maxPeople){
                    maxPeople = currentPeople;
                }
            }
            System.out.println(maxPeople);
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/HOSTELROOM)
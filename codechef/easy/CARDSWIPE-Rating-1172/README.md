# CARDSWIPE - Rating 1172

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Card Swipe

In the bustling CodeChef office, the entrance is equipped with a high-tech card swipe system. Each employee is assigned a unique ID card that they use to swipe in and out of the building.

The system records every swipe, capturing the first swipe of an ID as in, second as out, third as in, and so on. Given an array $A$ consisting of $N$ IDs denoting $N$ swipes throughout the day, find the **maximum** number of people in the office at any time.

Note that there is nobody inside the office before the first swipe.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of multiple lines of input.
- The first line of each test case contains an integer $N$ — the number of swipes throughout the day.
- The next line contains $N$ space-separated integers denoting the ID of the $i^{th}$ swipe.
### Output Format

For each test case, output on a new line, the **maximum** number of people in the office at any time.

### Constraints
- $1 \leq T \leq 2\cdot 10^5$
- $1 \leq N \leq 2\cdot 10^5$
- $1 \leq A_i \leq N$
- The sum of $N$ over all test cases won't exceed $10^6$.
### Sample 1:
Input
Output
```
4
4
1 2 2 1
4
1 1 1 2
5
3 5 2 4 1
5
1 2 1 5 4

```
```
2
2
5
3

```
### Explanation:

 **Test case $1$:** Consider the following order of swipes:

- Person $1$ swipes and enters the office.
- Person $2$ swipes and enters the office.
- Person $2$ swipes and leaves the office.
- Person $1$ swipes and leaves the office.

Thus, the maximum number of people in the office at any time is $2$.

 **Test case $2$:** Consider the following order of swipes:

- Person $1$ swipes and enters the office.
- Person $1$ swipes and leaves the office.
- Person $1$ swipes and enters the office.
- Person $2$ swipes and enters the office.

Thus, the maximum number of people in the office at any time is $2$.

 **Test case $3$:** Five people swipe and enter the office. Thus, the maximum number of people in the office is $5$.

 **Test case $4$:** Consider the following order of swipes:

- Person $1$ swipes and enters the office.
- Person $2$ swipes and enters the office.
- Person $1$ swipes and leaves the office.
- Person $5$ swipes and enters the office.
- Person $4$ swipes and enters the office.

Thus, the maximum number of people in the office at any time is $3$. Their IDs are $2, 5,$ and $4$.

## Solution

**Language:** Java  
**Runtime:** 1.19 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T17:09:13.056Z  

```java
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            boolean[] inside = new boolean[n + 1];
            int count = 0, max = 0;

            for (int i = 0; i < n; i++) {
                int id = sc.nextInt();

                if (inside[id]) {
                    count--;
                    inside[id] = false;
                } else {
                    count++;
                    inside[id] = true;
                }

                max = Math.max(max, count);
            }

            System.out.println(max);
        }
        sc.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/CARDSWIPE)
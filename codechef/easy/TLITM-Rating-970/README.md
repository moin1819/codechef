# TLITM - Rating 970

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Traffic Light Timer

A traffic light repeatedly follows the sequence:

 **Red $\rightarrow$ Green $\rightarrow$ Yellow $\rightarrow$ Red $\rightarrow \cdots$** 

The Red light remains active for $R$ seconds, the Green light for $G$ seconds, and the Yellow light for $Y$ seconds.

The simulation begins at **second $1$ with the Red light**. In every complete cycle:

- the first $R$ seconds are `Red`,
- the next $G$ seconds are `Green`,
- the next $Y$ seconds are `Yellow`.

After these $R+G+Y$ seconds, the same cycle starts again from `Red`.

For each test case, you are given the durations $R$, $G$, and $Y$, along with a total duration $X$.

Print the light that is active at **each second from $1$ to $X$**, in order.

### Input Format

The first line contains an integer $T$ — the number of test cases.

Each of the next $T$ lines contains four space-separated integers $R$, $G$, $Y$, and $X$, where:

- $R$ is the duration of the Red light,
- $G$ is the duration of the Green light,
- $Y$ is the duration of the Yellow light,
- $X$ is the total number of seconds to simulate.
### Output Format

For each test case, print X space-separated words on a new line, indicating the light active at each second.

Each word will be one of `Red`, `Green`, or `Yellow`.

### Constraints
- $1 \le T \le 100$
- $1 \le R,G,Y \le 100$
- $1 \le X \le 1000$
### Sample 1:
Input
Output
```
3
2 1 1 5
1 1 1 6
3 1 2 10
```
```
Red Red Green Yellow Red
Red Green Yellow Red Green Yellow
Red Red Red Green Yellow Yellow Red Red Red Green
```
### Explanation:

For the first test case, one complete cycle is:

`Red Red Green Yellow`

After $4$ seconds, the cycle starts again with `Red`. Hence, for $5$ seconds the sequence is:

`Red Red Green Yellow Red`

For the second test case, every light remains active for $1$ second. Therefore, the cycle

`Red Green Yellow`

repeats twice during the $6$ seconds.

For the third test case, Red lasts $3$ seconds, Green lasts $1$ second, and Yellow lasts $2$ seconds. One complete cycle is:

`Red Red Red Green Yellow Yellow`

The cycle then begins again from `Red`, giving:

`Red Red Red Green Yellow Yellow Red Red Red Green`

## Solution

**Language:** Java  
**Runtime:** 0.46 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T17:25:29.606Z  

```java

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int r = sc.nextInt();
            int g = sc.nextInt();
            int y = sc.nextInt();
            int x = sc.nextInt();

            for (int i = 0; i < x; i++) {
                int time = i % (r + g + y);

                if (time < r)
                    System.out.print("Red ");
                else if (time < r + g)
                    System.out.print("Green ");
                else
                    System.out.print("Yellow ");
            }

            System.out.println();
        }

        sc.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/TLITM)
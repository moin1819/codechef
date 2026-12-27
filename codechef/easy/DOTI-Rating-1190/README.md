# DOTI - Rating 1190

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Delivery on Time

A delivery vehicle starts from the depot at `(0, 0)` and must visit $N$ customers in the **given order**.

Customer $i$ is located at $(x_i, y_i)$ and can receive the delivery only during the time interval $[L_i, R_i]$.

The vehicle starts at time `0` and moves at a speed of **1 unit per minute**. The travel time between two positions $(x_1,y_1)$ and $(x_2,y_2)$ is their Manhattan distance, $|x_1-x_2|+|y_1-y_2|$.

If the vehicle reaches a customer before $L_i$, it may **wait** until time $L_i$. If it reaches after $R_i$, the delivery cannot be completed.

After visiting all customers, the vehicle returns to the depot. There is no time restriction on the return journey.

Find the **total distance travelled** if every delivery can be completed within its time window. Otherwise, print `-1`.

### Input Format
- The first line contains an integer $N$ — the number of customers.
- Each of the next $N$ lines contains four space-separated integers $x_i$, $y_i$, $L_i$, and $R_i$ — the position of the customer and its delivery time window.
### Output Format

Print the total distance travelled after visiting all customers and returning to the depot.

If any delivery cannot be completed within its time window, print `-1`.

### Constraints
- $1 \le N \le 10^5$
- $-10^6 \le x_i,y_i \le 10^6$
- $0 \le L_i \le R_i \le 10^{18}$
### Sample 1:
Input
Output
```
3
1 0 0 10
2 0 5 15
3 0 10 20
```
```
6
```
### Explanation:

The vehicle reaches the first customer at time `1`.

It reaches the second customer at time `2` and waits until time `5`. It then reaches the third customer at time `6` and waits until time `10`.

All deliveries are completed within their time windows.

The route is:

`(0,0)` $\rightarrow$ `(1,0)` $\rightarrow$ `(2,0)` $\rightarrow$ `(3,0)` $\rightarrow$ `(0,0)`

The total distance travelled is **6**.

### Sample 2:
Input
Output
```
2
4 0 0 4
10 0 5 8
```
```
-1
```
### Explanation:

The vehicle reaches the first customer at time `4`, which is within the allowed time window.

The second customer is `6` units away, so the vehicle reaches there at time `10`.

Since its time window ends at time `8`, the delivery cannot be completed.

Therefore, the answer is `-1`.

## Solution

**Language:** Java  
**Runtime:** 0.87 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T17:16:57.608Z  

```java

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long x = 0, y = 0, time = 0, distance = 0;

        for (int i = 0; i < n; i++) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            long l = sc.nextLong();
            long r = sc.nextLong();

            long d = Math.abs(a - x) + Math.abs(b - y);

            time += d;
            distance += d;

            time = Math.max(time, l);

            if (time > r) {
                System.out.println(-1);
                return;
            }

            x = a;
            y = b;
        }
        distance += Math.abs(x) + Math.abs(y);
        System.out.println(distance);
        sc.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/DOTI)
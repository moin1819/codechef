# MINOI

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Minimum Initial Oil

An oil tank can store at most $C$ litres of oil. Initially, you may fill the tank with any integer amount $X$, where $0 \le X \le C$.

There are $N$ people standing in a queue, and they are served one by one in the given order. Their requests are described by an array $A$:

- $A_i = 1$ means the $i$-th person wants to **sell 1 litre** of oil to the tank.
- $A_i = -1$ means the $i$-th person wants to **buy 1 litre** of oil from the tank.

If a person wants to sell oil when the tank is already full, the request cannot be completed and a **disturbance** occurs.

Similarly, if a person wants to buy oil when the tank is empty, the request cannot be completed and a disturbance occurs.

Whenever a request cannot be completed, the amount of oil in the tank remains unchanged.

Choose the initial amount $X$ so that the **total number of disturbances is as small as possible**. If more than one value of $X$ gives this minimum number of disturbances, choose the **smallest such $X$**.

Find the **smallest initial amount of oil $X$** for which the total number of disturbances is minimized.

### Input Format

The first line contains two space-separated integers $N$ and $C$ — the number of people and the capacity of the tank.

The second line contains $N$ space-separated integers $A_1,A_2,\ldots,A_N$, describing the requests in queue order.

### Output Format

Print a single integer — the smallest initial amount $X$ that results in the minimum possible number of disturbances.

### Constraints
- $1 \le N \le 10^5$
- $1 \le C \le 10^5$
- $A_i \in \{-1,1\}$
### Sample 1:
Input
Output
```
3 3
-1 1 1
```
```
1
```
### Explanation:

Starting with $1$ litre, the first person buys 1 litre, leaving the tank empty. The next two people each sell 1 litre, leaving the tank with $2$ litres.

No disturbance occurs, and $1$ is the smallest initial amount for which this is possible.

### Sample 2:
Input
Output
```
3 2
-1 -1 1
```
```
2
```
### Explanation:

Starting with $2$ litres, the first two people each buy 1 litre, reducing the amount of oil to $0$. The third person then sells 1 litre.

No disturbance occurs. Any smaller initial amount causes at least one disturbance, so the answer is `2`.

## Solution

**Language:** Java  
**Runtime:** 0.49 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T09:21:17.751Z  

```java

import java.util.*;

class Main {
    static class Node {
        int cost, start;

        Node(int cost, int start) {
            this.cost = cost;
            this.start = start;
        }
    }

    static Node better(Node a, Node b) {
        if (a.cost < b.cost) return a;
        if (b.cost < a.cost) return b;
        return a.start < b.start ? a : b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int c = sc.nextInt();

        Deque<Node> dq = new ArrayDeque<>();

        for (int i = 0; i <= c; i++) {
            dq.addLast(new Node(0, i));
        }

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();

            if (x == 1) {
                Node a = dq.removeLast();
                Node b = dq.removeLast();

                b = better(b, new Node(a.cost + 1, a.start));

                dq.addFirst(new Node(1000000000, -1));
                dq.addLast(b);

            } else {
                Node a = dq.removeFirst();
                Node b = dq.removeFirst();

                a = better(new Node(a.cost + 1, a.start), b);

                dq.addFirst(a);
                dq.addLast(new Node(1000000000, -1));
            }
        }

        Node ans = new Node(1000000000, -1);

        for (Node x : dq) {
            if (x.start != -1)
                ans = better(ans, x);
        }

        System.out.println(ans.start);

        sc.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/MINOI)
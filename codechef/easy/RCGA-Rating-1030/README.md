# RCGA - Rating 1030

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Round Card Game

Suneet and Slavic each have **two cards**, with each card having a value between `1` and `10`.

Suneet's cards have values $a_1$ and $a_2$, while Slavic's cards have values $b_1$ and $b_2$.

The game consists of exactly **two rounds**. In each round, both players reveal one of their remaining cards. The player with the greater card value wins that round. If both cards have the same value, the round is a draw.

After two rounds, Suneet wins the game if he has won **strictly more rounds** than Slavic.

Each player can choose either of their two cards for the first round, with the remaining card used in the second round. Therefore, there are exactly **4 possible ways** the game can be played. Two cards are treated as separate choices even if they have the same value.

Find the **number of ways in which Suneet wins the game**.

### Input Format

The first line contains four space-separated integers $a_1$, $a_2$, $b_1$, and $b_2$.

### Output Format

Print a single integer — the number of ways in which Suneet wins the game.

### Constraints
- $1 \le a_1,a_2,b_1,b_2 \le 10$
### Sample 1:
Input
Output
```
3 8 2 6
```
```
2
```
### Explanation:

Among the four possible orders in which the cards can be played, Suneet wins in exactly **2** of them.

Therefore, the answer is `2`.

### Sample 2:
Input
Output
```
1 1 1 1
```
```
0
```
### Explanation:

Every round is a draw regardless of the order in which the cards are played.

Therefore, Suneet wins in `0` ways.

## Solution

**Language:** Java  
**Runtime:** 0.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T17:32:15.440Z  

```java
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a1 = sc.nextInt();
        int a2 = sc.nextInt();
        int b1 = sc.nextInt();
        int b2 = sc.nextInt();
        int ans = 0;
        for (int i = 0; i < 2; i++){
            for (int j = 0; j < 2; j++){
                int s = 0, b = 0;
                int x = (i == 0) ? a1 : a2;
                int y = (j == 0) ? b1 : b2;
                int x2 = (i == 0) ? a2 : a1;
                int y2 = (j == 0) ? b2 : b1;
                if (x > y) s++;
                else if (x < y) b++;
                if (x2 > y2) s++;
                else if (x2 < y2) b++;
                if (s > b) ans++;
            }
        }
        System.out.println(ans);
        sc.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/RCGA)
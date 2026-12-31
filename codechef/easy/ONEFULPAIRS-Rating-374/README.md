# ONEFULPAIRS - Rating 374

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Oneful Pairs

Chef defines a pair of positive integers $(a, b)$ to be a $\text{Oneful Pair}$, if

$a + b + (a \cdot b) = 111$

For example, $(1, 55)$ is a $\text{Oneful Pair}$, since $1 + 55 + (1 \cdot 55) = 56 + 55 = 111$. But $(1, 56)$ is not a $\text{Oneful Pair}$, since $1 + 56 + (1 \cdot 56) = 57 + 56 = 113 \neq 111$.

Given two positive integers $a$ and $b$, output `Yes` if they are a $\text{Oneful Pair}$. And `No` otherwise.

### Input Format

The only line of input contains two space-separated integers $a$ and $b$.

### Output Format

Output `Yes`, if $(a, b)$ form a $\text{Oneful Pair}$. Output `No` if they do not.

You may print each character of `Yes` and `No` in uppercase or lowercase (for example, `yes`, `yEs`, `Yes` will be considered identical).

### Constraints
- $1 \leq a, b \leq 1000$
### Sample 1:
Input
Output
```
1 55

```
```
Yes

```
### Explanation:

$(1, 55)$ is a $\text{Oneful Pair}$, since $1 + 55 + (1 \cdot 55) = 56 + 55 = 111$.

### Sample 2:
Input
Output
```
1 56

```
```
No
```
### Explanation:

$(1, 56)$ is not a $\text{Oneful Pair}$, since $1 + 56 + (1 \cdot 56) = 57 + 56 = 113 \neq 111$

## Solution

**Language:** C  
**Runtime:** 0.00 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T02:17:07.029Z  

```c
#include <stdio.h>

int main() {
    int a, b;
    scanf("%d %d", &a, &b);
    if (a + b + (a * b) == 111){
        printf("Yes\n");
    }else{
        printf("No\n");
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/ONEFULPAIRS)
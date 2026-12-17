# RECTANGL - Rating 1146

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Rectangle

You are given four integers **a**, **b**, **c** and **d**. Determine if there's a rectangle such that the lengths of its sides are **a**, **b**, **c** and **d** (in any order).

### Input

- The first line of the input contains a single integer **T** denoting the number of test cases. The description of **T** test cases follows.
- The first and only line of each test case contains four space-separated integers **a**, **b**, **c** and **d**.

### Output

For each test case, print a single line containing one string "YES" or "NO".

### Constraints
- 1 ≤ **T** ≤ 1,000
- 1 ≤ **a**, **b**, **c**, **d** ≤ 10,000
### Subtasks

 **Subtask #1 (100 points):** original constraints

### Sample 1:
Input
Output
```
3
1 1 2 2
3 2 2 3
1 2 2 2
```
```
YES
YES
NO
```

## Solution

**Language:** Java  
**Runtime:** 0.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-17T08:22:58.498Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;
class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()){
            int t = scanner.nextInt();
            while (t-- > 0){
                int[] sides = new int[4];
                sides[0] = scanner.nextInt();
                sides[1] = scanner.nextInt();
                sides[2] = scanner.nextInt();
                sides[3] = scanner.nextInt();
                Arrays.sort(sides);
                if (sides[0] == sides[1] && sides[2] == sides[3]){
                    System.out.println("YES");
                }else{
                    System.out.println("NO");
                }
            }
        }
        scanner.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/RECTANGL)
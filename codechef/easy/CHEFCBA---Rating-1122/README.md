# CHEFCBA - Rating 1122

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Chef and Proportion

Chef recently learned about ratios and proportions. He wrote some positive integers  **a, b, c, d**  on a paper. Chef wants to know whether he can shuffle these numbers so as to make some proportion? Formally, four numbers  **x, y, z, w**  are said to make a proportion if ratio of  **x : y**  is same as that of  **z : w**.

### Input

Only line of the input contains four space separated positive integers -  **a, b, c, d**.

### Output

Print "Possible" if it is possible to shuffle  **a, b, c, d**  to make proportion, otherwise "Impossible" (without quotes).

### Constraints
- 1 ≤ a, b, c, d ≤ 1000
### Sample 1:
Input
Output

```
1 2 4 2
```

```
Possible
```

### Explanation:

By swapping 4 and the second 2, we get 1 2 2 4. Note that 1 2 2 4 make proportion as 1 : 2 = 2 : 4. Hence answer is "Possible"

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T09:46:49.099Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        
        // Read the four integers
        int[] arr = new int[4];
        for (int i = 0; i < 4; i++) {
            arr[i] = scanner.nextInt();
        }
        
        // Sort the array
        Arrays.sort(arr);
        
        // Check the proportion using cross-multiplication: arr[0] : arr[1] = arr[2] : arr[3]
        // Which translates to: arr[0] * arr[3] == arr[1] * arr[2]
        if (arr[0] * arr[3] == arr[1] * arr[2]) {
            System.out.println("Possible");
        } else {
            System.out.println("Impossible");
        }
        
        scanner.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/CHEFCBA)
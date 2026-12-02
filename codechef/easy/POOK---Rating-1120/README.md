# POOK - Rating 1120

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T14:20:58.814Z  

```java
import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        if (!scanner.hasNextInt()) return;
        int t = scanner.nextInt();
        
        while (t-- > 0) {
            long n = scanner.nextLong();
            long b = scanner.nextLong();
            long m = scanner.nextLong();
            
            long totalTime = 0;
            
            while (n > 0) {
                long problemsToSolve = (n + 1) / 2;
                
                totalTime += problemsToSolve * m;
                
                n -= problemsToSolve;
                
                if (n > 0) {
                    totalTime += b;
                }
                
                m *= 2;
            }
            
            System.out.println(totalTime);
        }
        
        scanner.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/POOK)
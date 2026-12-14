# MAX_BIN - Rating 1141

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T18:12:20.879Z  

```java
import java.util.Scanner;
class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int t = scanner.nextInt();
            while (t-- > 0) {
                int x = scanner.nextInt();
                System.out.println((x - 1) + " " + x + " " + (x + 1));
            }
        }
        scanner.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/MAX_BIN)
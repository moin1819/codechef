# KOL15A - Rating 1123

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T08:38:11.377Z  

```java
import java.util.Scanner;
class Main{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0){
            long L = sc.nextLong();
            long K = sc.nextLong();
            System.out.println(L % K == 0 ? 0 : 1);
        }
        sc.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/KOL15A)
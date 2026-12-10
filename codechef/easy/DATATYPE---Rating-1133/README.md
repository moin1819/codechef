# DATATYPE - Rating 1133

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T07:54:23.483Z  

```java
import java.util.*;
class Main {
    static int sumOfDigits(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int max = 0;
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    int product = a[i] * a[j];
                    int sum = sumOfDigits(product);
                    max = Math.max(max, sum);
                }
            }
            System.out.println(max);
        }
        sc.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/DATATYPE)
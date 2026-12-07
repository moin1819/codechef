# PETSTORE - Rating 1125

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T02:04:05.688Z  

```java
import java.util.Scanner;
class Main {
    static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            int chef = 0;
            int morty = 0;
            for (int i = 0; i < N; i++) {
                int A = sc.nextInt();
                int B = sc.nextInt();
                int powerA = digitSum(A);
                int powerB = digitSum(B);
                if (powerA > powerB) {
                    chef++;
                } 
                else if (powerB > powerA) {
                    morty++;
                } 
                else {
                    chef++;
                    morty++;
                }
            }
            if (chef > morty) {
                System.out.println("0 " + chef);
            } 
            else if (morty > chef) {
                System.out.println("1 " + morty);
            } 
            else {
                System.out.println("2 " + chef);
            }
        }
        sc.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/PETSTORE)
# ZIZAMD

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Zigzag Message Decryption

A message is encrypted using a rectangular grid with $C$ columns.

Before encryption, padding characters may be added to the end of the message so that it completely fills the grid. The message is then written **column by column, from top to bottom**.

The encrypted message is obtained by reading the rows of the grid in a zigzag manner: the first row is read from left to right, the second from right to left, the third from left to right, and so on.

For example, `madeinindiaz` with $C=3$ is arranged as:

m i d a n i d i a e n z

Reading the rows alternately gives:

`mid` $\rightarrow$ `ina` $\rightarrow$ `dia` $\rightarrow$ `zne`

Thus, the encrypted message is `midinadiazne`.

You are given the encrypted message $M$ and the number of columns $C$. Find the **original padded message**.

### Input Format
- The first line contains the encrypted string $M$.
- The second line contains an integer $C$ — the number of columns used during encryption.
### Output Format
- Print the original message, including any padding characters added during encryption.
### Constraints
- $1 \le |M| \le 10^5$
- $1 \le C \le |M|$
- $|M|$ is divisible by $C$
- $M$ consists of alphanumeric characters.
### Sample 1:
Input
Output
```
midinadiazne
3
```
```
madeinindiaz
```
### Explanation:

m i d a n i d i a e n z

Reading this grid **column by column from top to bottom** gives `madeinindiaz`.

Therefore, the original message is `madeinindiaz`.

### Sample 2:
Input
Output
```
topper
1
```
```
topper
```
### Explanation:

With only one column, the order of the characters does not change.

Therefore, the original message is `topper`.

## Solution

**Language:** Java  
**Runtime:** 0.47 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T07:56:27.409Z  

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String m = sc.next();
        int c = sc.nextInt();

        int r = m.length() / c;
        char[][] arr = new char[r][c];

        int index = 0;

        // Fill the grid row by row in zigzag order
        for (int i = 0; i < r; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < c; j++) {
                    arr[i][j] = m.charAt(index++);
                }
            } else{
                for (int j = c - 1; j >= 0; j--) {
                    arr[i][j] = m.charAt(index++);
                }
            }
        }
        for (int j = 0; j < c; j++) {
            for (int i = 0; i < r; i++) {
                System.out.print(arr[i][j]);
            }
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/ZIZAMD)
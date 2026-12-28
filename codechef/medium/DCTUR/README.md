# DCTUR

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Dice Turns

A group of girls roll a die one after another.

During a girl's turn, if she rolls a number from `1` to `5`, her turn ends and the next girl takes the die. If she rolls a `6`, she continues rolling until she gets a number other than `6`.

You are given a string $S$ representing the sequence of die rolls in order. Each character represents one roll.

A sequence is **invalid** if it contains any character other than `1`, `2`, `3`, `4`, `5`, or `6`.

Find the number of girls who took their turn. If the sequence is invalid, print `-1`.

For example, in `3662123`, the rolls can be grouped as:

`3` $\rightarrow$ `662` $\rightarrow$ `1` $\rightarrow$ `2` $\rightarrow$ `3`

Therefore, $5$ girls took their turns.

### Input Format
- The first line contains the string $S$ representing the sequence of die rolls.
### Output Format

Print the number of girls who took their turn.

If the sequence is invalid, print `-1`.

### Constraints
- $1 \le |S| \le 10^5$
- $S$ consists of digits.
### Sample 1:
Input
Output
```
3662123
```
```
5
```
### Explanation:

The rolls are grouped as:

3 $\rightarrow$ 662 $\rightarrow$ 1 $\rightarrow$ 2 $\rightarrow$ 3

Hence, $5$ girls took their turns.

### Sample 2:
Input
Output
```
36621237
```
```
-1
```
### Explanation:

The sequence contains $7$, which is not a possible outcome of a standard die.

Therefore, the sequence is invalid.

## Solution

**Language:** Java  
**Runtime:** 0.04 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T07:50:54.561Z  

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
class Codechef{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String S = br.readLine();
        if (S == null) return;
        S = S.trim();
        int len = S.length();
        if (len == 0){
            System.out.println(0);
            return;
        }
        int turns = 0;
        for (int i = 0; i < len; i++){
            char c = S.charAt(i);
            if (c >= '1' && c <= '5'){
                turns++;
            } 
            else if (c == '6'){
            } 
            else {
                System.out.println(-1);
                return;
            }
        }
        if (S.charAt(len - 1) == '6') {
            turns++;
        }
        System.out.println(turns);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DCTUR)
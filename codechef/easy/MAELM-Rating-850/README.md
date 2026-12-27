# MAELM - Rating 850

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Matrix Element Match

You are given an $N \times N$ matrix $A$ and an $M \times M$ matrix $B$.

Matrix $B$ is considered present in $A$ if every element of $B$ can be matched with an equal element in $A$, **regardless of its position**.

Each occurrence in $A$ can be used only once. Therefore, if a value appears multiple times in $B$, it must appear at least the same number of times in $A$.

For example, if `5` appears twice in $B$, then $A$ must also contain at least two occurrences of `5`.

Determine whether all elements of $B$ can be matched in $A$.

### Input Format
- The first line contains an integer $N$ — the size of matrix $A$.
- The second line contains an integer $M$ — the size of matrix $B$.
- Each of the next $N$ lines contains $N$ space-separated integers representing matrix $A$.
- Each of the next $M$ lines contains $M$ space-separated integers representing matrix $B$.
### Output Format

Print `TRUE` if every element of $B$ can be matched with an equal element in $A$, using each occurrence in $A$ at most once.

Otherwise, print `FALSE`.

### Constraints
- $1 \le M \le N \le 500$
- $-10^9 \le A_{i,j}, B_{i,j} \le 10^9$
### Sample 1:
Input
Output
```
3
2
1 7 2
8 3 6
9 5 3
1 2
3 3
```
```
TRUE
```
### Explanation:

Matrix $B$ contains `1`, `2`, `3`, and `3`.

Each of these values is present in matrix $A$, so the answer is `TRUE`.

### Sample 2:
Input
Output
```
3
3
1 2 3
4 5 6
7 8 9
1 2 2
4 5 5
7 8 8
```
```
FALSE
```
### Explanation:

Matrix $B$ requires two occurrences each of `2`, `5`, and `8`.

Matrix $A$ contains only one occurrence of each of these values.

Therefore, all elements of $B$ cannot be matched, and the answer is `FALSE`.

## Solution

**Language:** Java  
**Runtime:** 0.62 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T17:22:05.155Z  

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.StringTokenizer;
public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        int N = Integer.parseInt(line.trim());
        line = br.readLine();
        if (line == null) return;
        int M = Integer.parseInt(line.trim());
        HashMap<Integer, Integer> freq = new HashMap<>();
        StringTokenizer st = null;
        for (int i = 0; i < N; i++){
            line = br.readLine();
            st = new StringTokenizer(line);
            for (int j = 0; j < N; j++){
                int val = Integer.parseInt(st.nextToken());
                freq.put(val, freq.getOrDefault(val, 0) + 1);
            }
        }
        boolean possible = true;
        for (int i = 0; i < M; i++){
            line = br.readLine();
            st = new StringTokenizer(line);
            for (int j = 0; j < M; j++){
                int val = Integer.parseInt(st.nextToken());
                if (!possible) continue;
                int count = freq.getOrDefault(val, 0);
                if (count <= 0){
                    possible = false;
                }else{
                    freq.put(val, count - 1);
                }
            }
        }
        if (possible){
            System.out.println("TRUE");
        } else {
            System.out.println("FALSE");
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/MAELM)
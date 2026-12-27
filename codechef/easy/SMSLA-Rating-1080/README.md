# SMSLA - Rating 1080

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### SMS Language

You are given a string $S$ consisting of lowercase English letters, spaces, and punctuation.

In a simplified SMS language, the following replacements are used:

- `yes` $\rightarrow$ `s`
- `you` $\rightarrow$ `u`
- `today` $\rightarrow$ `2day`
- `why` $\rightarrow$ `y`

These replacements are applied wherever the corresponding sequence appears in the text, even if it is part of a larger word.

For example, `yesterday` becomes `sterday`, while `your` becomes `ur`.

All other characters, including spaces and punctuation, remain unchanged.

Find the **SMS form of the given text**.

### Input Format

The first line contains the string $S$.

### Output Format

Print the string after applying all the SMS replacements.

### Constraints
- $1 \le |S| \le 200$
- $S$ contains lowercase English letters, spaces, and punctuation.
### Sample 1:
Input
Output
```
yesterday comes after today for your kid yes
```
```
sterday comes after 2day for ur kid s
```
### Explanation:

The replacements are:

`yesterday` $\rightarrow$ `sterday` `today` $\rightarrow$ `2day` `your` $\rightarrow$ `ur` `yes` $\rightarrow$ `s`

Therefore, the resulting text is:

`sterday comes after 2day for ur kid s`

### Sample 2:
Input
Output
```
why is today a working day for you?
```
```
y is 2day a working day for u?
```
### Explanation:

`why`, `today`, and `you` are replaced by `y`, `2day`, and `u` respectively.

The question mark remains unchanged.

## Solution

**Language:** Java  
**Runtime:** 0.03 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T17:20:22.293Z  

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String S = br.readLine();
        if (S == null) return;
        StringBuilder sb = new StringBuilder();
        int N = S.length();
        int i = 0;
        while (i < N){
            if (S.startsWith("today", i)){
                sb.append("2day");
                i += 5;
            } else if (S.startsWith("yes", i)){
                sb.append("s");
                i += 3;
            } else if (S.startsWith("you", i)){
                sb.append("u");
                i += 3;
            } else if (S.startsWith("why", i)){
                sb.append("y");
                i += 3;
            } else {
                sb.append(S.charAt(i));
                i++;
            }
        }
        System.out.println(sb.toString());
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/SMSLA)
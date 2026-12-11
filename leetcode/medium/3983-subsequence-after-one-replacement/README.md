# Subsequence After One Replacement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given two strings `s` and `t` consisting of lowercase English letters.

You may choose  **at most**  one index in `s` and replace the character at that index with any lowercase English letter.

Return `true` if it is possible to make `s` a subsequence of `t`; otherwise, return `false`.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "cat", t = "chat"

 **Output:**  true

 **Explanation:** 

- Replace s[1] from 'a' to 'h'. The resulting string is "cht".
- "cht" is a subsequence of "chat" because we can match 'c', 'h', and 't' in order.

 **Example 2:** 

 **Input:**  s = "plane", t = "apple"

 **Output:**  false

 **Explanation:** 

- The characters 'p', 'l', and 'e' can be matched in t, but the remaining characters cannot be matched while preserving the required order.
- Even after replacing any one character in s, it is impossible to make s a subsequence of t.

 

 **Constraints:** 

- 1 <= s.length, t.length <= 105
- s and t consist only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 11 ms (beats 100.00%)  
**Memory:** 47.3 MB (beats 73.53%)  
**Submitted:** 2026-12-11T12:29:53.904Z  

```java
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n1 = s.length(), n2 = t.length();
        int i = -1, j = -1;
        if (n1 > n2) return false;              // s cannot fit inside t
        for (int k = 0; k < n1; k++) {
            char ch = s.charAt(k);
            while (j + 1 < n2 && t.charAt(j + 1) != ch) j++;    // j stops just before the next ch
            j = Math.min(i + 1, j + 1);                         // Pull j back to at most i+1
            while (i + 1 < n2 && t.charAt(i + 1) != ch) i++;
            i++;                                // i lands on the next ch (or n2)
            if (j >= n2) return false;          // j ran off the end of t
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/subsequence-after-one-replacement/)
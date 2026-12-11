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
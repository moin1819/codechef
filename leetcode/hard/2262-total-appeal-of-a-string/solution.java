
class Solution {
    public long appealSum(String s) {
        int n = s.length();

        int[] last = new int[26];

        // Initialize previous positions to -1
        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';

            // Calculate contribution
            ans += (long)(i - last[c]) * (n - i);

            // Update last occurrence
            last[c] = i;
        }

        return ans;
    }
}

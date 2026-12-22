import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef{
    public static void main (String[] args) throws java.lang.Exception{
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();
            int[] h = new int[n];
            int maxHealth = 0;
            long singleTargetTime = 0;
            for (int i = 0; i < n; i++) {
                h[i] = sc.nextInt();
                if (h[i] > maxHealth) {
                    maxHealth = h[i];
                }
                singleTargetTime += (h[i] + x - 1) / x;
            }
            long ans = Math.min(singleTargetTime, maxHealth);
            System.out.println(ans);
        }
        
        sc.close();
    }
}
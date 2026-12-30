import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        
        if (!scanner.hasNextInt()) return;
        int t = scanner.nextInt();
        
        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] l = new int[n];
            int[] r = new int[n];
            
            for (int i = 0; i < n; i++) {
                l[i] = scanner.nextInt();
            }
            
            for (int i = 0; i < n; i++) {
                r[i] = scanner.nextInt();
            }
            
            long maxLR = -1;
            int maxR = -1;
            int bestIndex = -1;
            
            for (int i = 0; i < n; i++) {
                long currentLR = (long) l[i] * r[i];
                
                if (currentLR > maxLR) {
                    maxLR = currentLR;
                    maxR = r[i];
                    bestIndex = i + 1; // 1-based indexing
                } else if (currentLR == maxLR) {
                    if (r[i] > maxR) {
                        maxR = r[i];
                        bestIndex = i + 1;
                    }
                }
            }
            
            System.out.println(bestIndex);
        }
        
        scanner.close();
    }
}
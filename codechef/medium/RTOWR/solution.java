import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line1 = br.readLine();
        if (line1 == null) return;
        long N = Long.parseLong(line1.trim());
        String W = br.readLine();
        if (W == null) return;
        W = W.trim();
        int L = W.length();
        int k = L / 2;
        int[] P = new int[L];
        if (L % 2 == 0) {
            for (int p = 0; p < k; p++) {
                P[p] = 2 * p;
            }
            for (int p = k; p < L; p++) {
                int q = p - k;
                P[p] = 2 * (k - 1 - q) + 1;
            }
        } else {
            for (int p = 0; p <= k; p++) {
                P[p] = 2 * p;
            }
            for (int p = k + 1; p < L; p++) {
                int q = p - (k + 1);
                P[p] = 2 * (k - 1 - q) + 1;
            }
        }
        
        boolean[] visited = new boolean[L];
        char[] W_orig = new char[L];
        
        // Find cycles to jump N steps in O(L) time
        for (int i = 0; i < L; i++) {
            if (!visited[i]) {
                ArrayList<Integer> cycle = new ArrayList<>();
                int curr = i;
                while (!visited[curr]) {
                    visited[curr] = true;
                    cycle.add(curr);
                    curr = P[curr];
                }
                
                int C = cycle.size();
                int steps = (int)(N % C);
                for (int j = 0; j < C; j++) {
                    int targetIdx = cycle.get((j + steps) % C);
                    W_orig[cycle.get(j)] = W.charAt(targetIdx);
                }
            }
        }
        
        System.out.println(new String(W_orig));
    }
}
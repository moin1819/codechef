import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        if (s == null) return;
        s = s.trim();
        
        long totalSum = 0;
        
        // Iterate through each digit from left to right
        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            int pos = i + 1; // 1-based position
            
            // Calculate digit^pos
            long power = 1;
            for (int j = 0; j < pos; j++) {
                power *= digit;
            }
            
            // Add (digit^pos * pos) to the total sum
            totalSum += power * pos;
        }
        
        System.out.println(totalSum);
    }
}
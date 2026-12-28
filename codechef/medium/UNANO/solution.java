import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        if (s == null) return;
        s = s.trim();
        
        int ans = 0;
        int count = 0;
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'w') {
                ans++; // Every 'w' must be underlined
                ans += count / 2; // Account for any accumulated 'v' pairs before this 'w'
                count = 0; // Reset the 'v' counter because 'w' breaks the sequence
            } else {
                count++;
            }
        }
        ans += count / 2;
        
        System.out.println(ans);
    }
}
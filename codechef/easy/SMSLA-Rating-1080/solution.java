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
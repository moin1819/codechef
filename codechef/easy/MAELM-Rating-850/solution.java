import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.StringTokenizer;
public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        int N = Integer.parseInt(line.trim());
        line = br.readLine();
        if (line == null) return;
        int M = Integer.parseInt(line.trim());
        HashMap<Integer, Integer> freq = new HashMap<>();
        StringTokenizer st = null;
        for (int i = 0; i < N; i++){
            line = br.readLine();
            st = new StringTokenizer(line);
            for (int j = 0; j < N; j++){
                int val = Integer.parseInt(st.nextToken());
                freq.put(val, freq.getOrDefault(val, 0) + 1);
            }
        }
        boolean possible = true;
        for (int i = 0; i < M; i++){
            line = br.readLine();
            st = new StringTokenizer(line);
            for (int j = 0; j < M; j++){
                int val = Integer.parseInt(st.nextToken());
                if (!possible) continue;
                int count = freq.getOrDefault(val, 0);
                if (count <= 0){
                    possible = false;
                }else{
                    freq.put(val, count - 1);
                }
            }
        }
        if (possible){
            System.out.println("TRUE");
        } else {
            System.out.println("FALSE");
        }
    }
}
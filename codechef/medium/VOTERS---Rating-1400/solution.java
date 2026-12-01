import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String[] parts = br.readLine().split(" ");
        int n1 = Integer.parseInt(parts[0]);
        int n2 = Integer.parseInt(parts[1]);
        int n3 = Integer.parseInt(parts[2]);
        
        // TreeMap automatically keeps the keys (voter IDs) sorted in ascending order
        Map<Integer, Integer> voterCount = new TreeMap<>();
        
        int totalElements = n1 + n2 + n3;
        for (int i = 0; i < totalElements; i++) {
            int id = Integer.parseInt(br.readLine());
            voterCount.put(id, voterCount.getOrDefault(id, 0) + 1);
        }
        
        StringBuilder sb = new StringBuilder();
        int count = 0;
        
        // Filter IDs that appear at least twice
        for (Map.Entry<Integer, Integer> entry : voterCount.entrySet()) {
            if (entry.getValue() >= 2) {
                count++;
                sb.append(entry.getKey()).append("\n");
            }
        }
        
        // Print total count and the final list
        System.out.println(count);
        System.out.print(sb);
    }
}
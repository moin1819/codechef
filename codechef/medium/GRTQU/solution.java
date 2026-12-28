import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        int[] count = new int[26];
        boolean[] visited = new boolean[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }

        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';

            if (!visited[index]) {
                for (int j = 0; j < count[index]; j++) {
                    ans.append(s.charAt(i));
                }

                visited[index] = true;
            }
        }

        System.out.println(ans);
    }
}
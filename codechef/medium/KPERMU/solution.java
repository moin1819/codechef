
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        List<Integer> list = new ArrayList<>();

        for (int i = 1; i <= n; i++)
            list.add(i);

        k--;

        StringBuilder ans = new StringBuilder();

        for (int i = n; i >= 1; i--) {
            int fact = 1;

            for (int j = 1; j < i; j++)
                fact *= j;

            int index = k / fact;

            ans.append(list.get(index));
            list.remove(index);

            k %= fact;
        }

        System.out.println(ans);
        sc.close();
    }
}

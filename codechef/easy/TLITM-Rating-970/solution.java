
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int r = sc.nextInt();
            int g = sc.nextInt();
            int y = sc.nextInt();
            int x = sc.nextInt();

            for (int i = 0; i < x; i++) {
                int time = i % (r + g + y);

                if (time < r)
                    System.out.print("Red ");
                else if (time < r + g)
                    System.out.print("Green ");
                else
                    System.out.print("Yellow ");
            }

            System.out.println();
        }

        sc.close();
    }
}

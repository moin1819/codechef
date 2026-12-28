import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int x = sc.nextInt();
        int y = sc.nextInt();

        if (a + b + c != x + y) {
            System.out.println("NO");
        }
        else if ((b <= x && c <= y) || (b <= y && c <= x) ||
                 (a <= x && c <= y) || (a <= y && c <= x) ||
                 (a <= x && b <= y) || (a <= y && b <= x)) {
            System.out.println("YES");
        }
        else {
            System.out.println("NO");
        }
    }
}
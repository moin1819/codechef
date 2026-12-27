import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            String a = sc.next();
            int sum = 0;

            for (int i = 0; i < a.length(); i++) {
                sum += a.charAt(i) - '0';
            }

            if (sum % 10 == 0)
                System.out.println("Valid");
            else
                System.out.println("Invalid");
        }

        sc.close();
    }
}

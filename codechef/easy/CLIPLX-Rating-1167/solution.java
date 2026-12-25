import java.util.Scanner;
class Codechef{
    public static void main (String[] args) throws java.lang.Exception{
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int t = scanner.nextInt();
            while (t-- > 0) {
                int x = scanner.nextInt();
                int y = scanner.nextInt();
                int minWins = Math.max(0, x - y);
                System.out.println(minWins);
            }
        }
        scanner.close();
    }
}
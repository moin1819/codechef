import java.util.*;
import java.lang.*;
import java.io.*;
class Codechef{
    public static void main (String[] args) throws java.lang.Exception{
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            int t = scanner.nextInt();
            while (t-- > 0) {
                long n = scanner.nextLong();
                long a = scanner.nextLong();
                long x = (long) Math.sqrt(n);
                long result = x * a;
                System.out.println(result);
            }
        }
        scanner.close();
    }
}
import java.util.*;
import java.lang.*;
import java.io.*;
class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()){
            int t = scanner.nextInt();
            while (t-- > 0){
                int[] a = new int[3];
                a[0] = scanner.nextInt();
                a[1] = scanner.nextInt();
                a[2] = scanner.nextInt();
                Arrays.sort(a);
                if (a[0] == a[1]){
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }
        }
        scanner.close();
    }
}
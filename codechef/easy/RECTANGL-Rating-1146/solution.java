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
                int[] sides = new int[4];
                sides[0] = scanner.nextInt();
                sides[1] = scanner.nextInt();
                sides[2] = scanner.nextInt();
                sides[3] = scanner.nextInt();
                Arrays.sort(sides);
                if (sides[0] == sides[1] && sides[2] == sides[3]){
                    System.out.println("YES");
                }else{
                    System.out.println("NO");
                }
            }
        }
        scanner.close();
    }
}
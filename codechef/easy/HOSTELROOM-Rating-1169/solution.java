import java.util.*;
import java.lang.*;
import java.io.*;
class Codechef{
    public static void main (String[] args) throws java.lang.Exception{
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            int x = scanner.nextInt();
            int maxPeople = x;
            int currentPeople = x;
            for (int i = 0; i < n; i++){
                int a = scanner.nextInt();
                currentPeople += a;
                if (currentPeople > maxPeople){
                    maxPeople = currentPeople;
                }
            }
            System.out.println(maxPeople);
        }
    }
}
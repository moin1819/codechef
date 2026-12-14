import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int T = scanner.nextInt();
        while (T-- > 0) {
            int G = scanner.nextInt();
            for (int j = 0; j < G; j++) {
                int I = scanner.nextInt(); 
                int N = scanner.nextInt(); 
                int Q = scanner.nextInt(); 
                if (N % 2 == 0 || I == Q) {
                    System.out.println(N / 2);
                } else {
                    System.out.println((N / 2) + 1);
                }
            }
        }
        scanner.close();
    }
}
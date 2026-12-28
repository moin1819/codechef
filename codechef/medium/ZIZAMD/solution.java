import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String m = sc.next();
        int c = sc.nextInt();

        int r = m.length() / c;
        char[][] arr = new char[r][c];

        int index = 0;

        // Fill the grid row by row in zigzag order
        for (int i = 0; i < r; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < c; j++) {
                    arr[i][j] = m.charAt(index++);
                }
            } else{
                for (int j = c - 1; j >= 0; j--) {
                    arr[i][j] = m.charAt(index++);
                }
            }
        }
        for (int j = 0; j < c; j++) {
            for (int i = 0; i < r; i++) {
                System.out.print(arr[i][j]);
            }
        }
    }
}
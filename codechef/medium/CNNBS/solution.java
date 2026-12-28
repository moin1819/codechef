import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        for (int i = 1; i <= n; i++){
            int num = i;
            int rotated = 0;
            boolean valid = true;
            while (num > 0) {
                int digit = num % 10;
                if (digit == 2 || digit == 3 || digit == 4 ||
                    digit == 5 || digit == 7){
                    valid = false;
                    break;
                }
                int mapped = digit;
                if (digit == 6) mapped = 9;
                else if (digit == 9) mapped = 6;
                rotated = rotated * 10 + mapped;
                num /= 10;
            }
            if (valid && rotated != i){
                count++;
            }
        }
        System.out.println(count);
    }
}
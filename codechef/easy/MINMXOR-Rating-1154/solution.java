import java.util.Scanner;
class Codechef {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            int[] A = new int[N];
            int xor = 0;
            for (int i = 0; i < N; i++){
                A[i] = sc.nextInt();
                xor = xor ^ A[i];
            }
            int min = xor;
            for (int i = 0; i < N; i++){
                int result = xor ^ A[i];

                if (result < min){
                    min = result;
                }
            }
            System.out.println(min);
        }
    }
}

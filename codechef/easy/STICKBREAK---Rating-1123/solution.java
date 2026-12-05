import java.util.Scanner;
class Main{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0){
            long L = sc.nextLong();
            long K = sc.nextLong();
            System.out.println(L % K == 0 ? 0 : 1);
        }
        sc.close();
    }
}

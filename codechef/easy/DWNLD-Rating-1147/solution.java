import java.util.Scanner;
class Codechef{
    public static void main (String[] args) throws java.lang.Exception{
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int tc = scanner.nextInt();
        for (int j = 0; j < tc; j++) {
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            int totalCost = 0;
            for (int i = 0; i < n; i++){
                int t = scanner.nextInt();
                int d = scanner.nextInt();
                if (t < k){
                    k -= t;
                }else{
                    totalCost += (t - k) * d;
                    k = 0;
                }
            }
            System.out.println(totalCost);
        }
    scanner.close();
    }
}
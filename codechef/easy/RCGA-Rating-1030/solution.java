import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a1 = sc.nextInt();
        int a2 = sc.nextInt();
        int b1 = sc.nextInt();
        int b2 = sc.nextInt();
        int ans = 0;
        for (int i = 0; i < 2; i++){
            for (int j = 0; j < 2; j++){
                int s = 0, b = 0;
                int x = (i == 0) ? a1 : a2;
                int y = (j == 0) ? b1 : b2;
                int x2 = (i == 0) ? a2 : a1;
                int y2 = (j == 0) ? b2 : b1;
                if (x > y) s++;
                else if (x < y) b++;
                if (x2 > y2) s++;
                else if (x2 < y2) b++;
                if (s > b) ans++;
            }
        }
        System.out.println(ans);
        sc.close();
    }
}

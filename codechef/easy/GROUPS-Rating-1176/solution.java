import java.util.Scanner;
class Codechef{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            int count = 0;
            for (int i = 0; i < s.length(); i++){
                if (s.charAt(i) == '1' &&
                   (i == s.length() - 1 || s.charAt(i + 1) == '0')){
                    count++;
                }
            }
            System.out.println(count);
        }
        sc.close();
    }
}

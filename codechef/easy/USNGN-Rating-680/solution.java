import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();
        int y = sc.nextInt();
        String year = String.valueOf(y);
        System.out.println(s + year.substring(2));
        sc.close();
    }
}

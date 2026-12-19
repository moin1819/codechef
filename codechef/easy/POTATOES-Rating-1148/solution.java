import java.util.*;
import java.lang.*;
import java.io.*;
class Codechef{
    public static boolean isPrime(int n){
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++){
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
	public static void main (String[] args) throws java.lang.Exception{
		Scanner scanner = new Scanner(System.in);
		if (scanner.hasNextInt()){
    		int t = scanner.nextInt();
    		while (t-- > 0){
    		    int x = scanner.nextInt();
    		    int y = scanner.nextInt();
    		    int sum = x + y;
    		    int z = 1;
    		    while (true) {
    		        if (isPrime(sum + z)){
    		            System.out.println(z);
    		            break;
    		        }
    		        z++;
    		    }
    		}
		}
		scanner.close();
	}
}
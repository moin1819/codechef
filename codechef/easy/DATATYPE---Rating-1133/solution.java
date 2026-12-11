import java.util.Scanner;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        
        // Read the number of test cases
        if (scanner.hasNextInt()) {
            int t = scanner.nextInt();
            
            // Loop through each test case
            while (t-- > 0) {
                int n = scanner.nextInt();
                int x = scanner.nextInt();
                
                // Calculate the cyclic value
                int result = x % (n + 1);
                
                // Print the result
                System.out.println(result);
            }
        }
        
        scanner.close();
    }
}
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        
        // Read the four integers
        int[] arr = new int[4];
        for (int i = 0; i < 4; i++) {
            arr[i] = scanner.nextInt();
        }
        
        // Sort the array
        Arrays.sort(arr);
        
        // Check the proportion using cross-multiplication: arr[0] : arr[1] = arr[2] : arr[3]
        // Which translates to: arr[0] * arr[3] == arr[1] * arr[2]
        if (arr[0] * arr[3] == arr[1] * arr[2]) {
            System.out.println("Possible");
        } else {
            System.out.println("Impossible");
        }
        
        scanner.close();
    }
}
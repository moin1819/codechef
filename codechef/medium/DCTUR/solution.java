import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
class Codechef{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String S = br.readLine();
        if (S == null) return;
        S = S.trim();
        int len = S.length();
        if (len == 0){
            System.out.println(0);
            return;
        }
        int turns = 0;
        for (int i = 0; i < len; i++){
            char c = S.charAt(i);
            if (c >= '1' && c <= '5'){
                turns++;
            } 
            else if (c == '6'){
            } 
            else {
                System.out.println(-1);
                return;
            }
        }
        if (S.charAt(len - 1) == '6') {
            turns++;
        }
        System.out.println(turns);
    }
}
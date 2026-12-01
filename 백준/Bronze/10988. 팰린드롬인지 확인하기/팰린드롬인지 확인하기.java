import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String str = br.readLine();
            int answer = 1;

            for(int left = 0, right = str.length() - 1; left < right; left++, right--){
                if(str.charAt(left) != str.charAt(right)){
                    answer = 0;
                    break;
                }
            }
            System.out.println(answer);
        }
    }
}
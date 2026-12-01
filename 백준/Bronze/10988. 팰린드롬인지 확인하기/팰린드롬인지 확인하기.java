import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        char[] chars = str.toCharArray();
        int index = chars.length - 1;
        int answer = 1;
        for(int i = 0; i <= index; i++) {
            if(chars[i] != chars[index--]) {
                answer--;
                break;
            }
        }
        System.out.println(answer);
        br.close();
    }
}
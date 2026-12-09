import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        while(true) {
            int[] inputs = Arrays.stream(br.readLine().split(" "))
                    .mapToInt(Integer::parseInt)
                    .toArray();

            int num0 = inputs[0];
            int num1 = inputs[1];

            if(num0 == 0 && num1 == 0) break;

            if(num1 % num0 == 0) {
                sb.append("factor").append("\n");
            } else if(num0 % num1 == 0) {
                sb.append("multiple").append("\n");
            } else {
                sb.append("neither").append("\n");
            }
        }
        System.out.println(sb);
        br.close();
    }
}
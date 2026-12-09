import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] inputs = Arrays.stream(br.readLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        int n = inputs[0];
        int k = inputs[1];
        int count = 0;
        int answer = 0;
        for(int i = 1; i <= n; i++) {
            if(n % i == 0) {
                count++;
                if(count == k) {
                    answer = i;
                    break;
                }
            }
        }
        System.out.println(answer);
        br.close();
    }
}
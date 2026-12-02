import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] arr = Arrays.stream(br.readLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();
        int num = arr[0];
        int n = arr[1];

        StringBuilder sb = new StringBuilder();
        while(num > 0) {
            int remainder = num % n;
            if(remainder >= 10) {
                sb.append((char) (remainder + 55));
            } else {
                sb.append(remainder);
            }
            num /= n;
        }
        System.out.println(sb.reverse());
        br.close();
    }
}
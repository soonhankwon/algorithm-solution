import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] input = Arrays.stream(br.readLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        int a = Math.min(input[0], input[2] - input[0]);
        int b = Math.min(input[1], input[3] - input[1]);

        System.out.println(Math.min(a, b));
        br.close();
    }
}
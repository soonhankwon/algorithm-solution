import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int x0 = Integer.MAX_VALUE;
        int x1 = Integer.MIN_VALUE;
        int y0 = Integer.MAX_VALUE;
        int y1 = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++) {
            int[] inputs = Arrays.stream(br.readLine().split(" "))
                    .mapToInt(Integer::parseInt)
                    .toArray();

            x0 = Math.min(x0, inputs[0]);
            x1 = Math.max(x1, inputs[0]);
            y0 = Math.min(y0, inputs[1]);
            y1 = Math.max(y1, inputs[1]);
        }

        System.out.println(Math.abs(x1 - x0) * Math.abs(y1 - y0));
        br.close();
    }
}
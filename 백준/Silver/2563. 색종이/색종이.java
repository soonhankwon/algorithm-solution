import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        boolean[][] whitePaper = new boolean[100][100];
        int t = Integer.parseInt(br.readLine());
        int sum = 0;
        for(int i = 0; i < t; i++) {
            int[] input = Arrays.stream(br.readLine().split(" "))
                    .mapToInt(Integer::parseInt)
                    .toArray();

            int x = input[0];
            for(int j = 0; j < 10; j++) {
                int y = input[1];
                for(int z = 0; z < 10; z++) {
                    if(!whitePaper[x - 1][y - 1]) sum++;
                    whitePaper[x - 1][y - 1] = true;
                    y++;
                }
                x++;
            }
        }
        System.out.println(sum);
        br.close();
    }
}
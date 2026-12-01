import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        char[] spaces = new char[n - 1];
        Arrays.fill(spaces, ' ');

        char[] stars = new char[2 * n - 1];
        Arrays.fill(stars, '*');

        StringBuilder sb = new StringBuilder();
        for(int i = -(n - 1); i <= n - 1; i++) {
            int spaceCount = Math.abs(i);
            int starCount = 2 * (n - spaceCount) - 1;

            sb.append(spaces, 0, spaceCount)
                    .append(stars, 0, starCount)
                    .append('\n');
        }
        System.out.println(sb);
        br.close();
    }
}

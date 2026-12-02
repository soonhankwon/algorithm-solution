import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < t; i++) {
            int n = Integer.parseInt(br.readLine());
            int[] arr = new int[4];
            arr[0] = n / 25;
            n %= 25;

            arr[1] = n / 10;
            n %= 10;

            arr[2] = n / 5;
            n %= 5;
            sb.append(arr[0]).append(" ").append(arr[1]).append(" ").append(arr[2]).append(" ").append(n).append("\n");
        }
        System.out.println(sb);
        br.close();
    }
}
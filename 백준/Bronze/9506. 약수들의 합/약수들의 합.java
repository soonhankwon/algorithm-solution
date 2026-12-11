import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        while(true) {
            int n = Integer.parseInt(br.readLine());
            if(n == -1) break;

            List<Integer> small = new ArrayList<>();
            List<Integer> large = new ArrayList<>();
            int sum = 1;
            for(int i = 2; i * i <= n; i++) {
                if(n % i == 0) {
                    small.add(i);
                    sum += i;

                    int pair = n / i;
                    if(i != pair) {
                        large.add(pair);
                        sum += pair;
                    }
                }
                if(sum > n) break;
            }
            if(sum == n) {
                sb.append(n).append(" = 1");
                for (Integer d : small) {
                    sb.append(" + ").append(d);
                }
                for(int i = large.size() - 1; i >= 0; i--) {
                    sb.append(" + ").append(large.get(i));
                }
                sb.append("\n");
            } else {
                sb.append(n).append(" is NOT perfect.\n");
            }
        }
        System.out.println(sb);
    }
}
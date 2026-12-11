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

            List<Integer> list = new ArrayList<>();
            int sum = 1;
            for(int i = 2; i <= (n / 2); i++) {
                if(n % i == 0) {
                    list.add(i);
                    sum += i;
                }
            }
            if(sum == n) {
                sb.append(n).append(" = 1 + ");
                int size = list.size();
                for(int i = 0; i < size; i++) {
                    if(i == size - 1) {
                        sb.append(list.get(i)).append('\n');
                    } else {
                        sb.append(list.get(i)).append(" + ");
                    }
                }
            } else {
                sb.append(n).append(" is NOT perfect.\n");
            }
        }
        System.out.println(sb);
    }
}
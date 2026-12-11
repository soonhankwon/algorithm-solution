import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        while(true) {
            int n = Integer.parseInt(br.readLine());
            if(n == -1) break;

            PriorityQueue<Integer> pq = new PriorityQueue<>();
            int sum = 1;
            for(int i = 2; i <= (n / 2); i++) {
                if(n % i == 0) {
                    pq.add(i);
                    sum += i;
                }
            }
            if(sum == n) {
                sb.append(n).append(" = 1 + ");
                while(!pq.isEmpty()) {
                    if(pq.size() == 1) {
                        sb.append(pq.poll()).append('\n');
                    } else {
                        sb.append(pq.poll()).append(" + ");
                    }
                }
            } else {
                sb.append(n).append(" is NOT perfect.\n");
            }
        }
        System.out.println(sb);
    }
}
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] inputs = Arrays.stream(br.readLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        int n = inputs[0];
        int k = inputs[1];
        List<Integer> largeDivisors = new ArrayList<>();
        int count = 0;
        int answer = 0;
        for(int i = 1; i * i <= n; i++) {
            if(n % i == 0) {
                count++;
                if(count == k) {
                    answer = i;
                    break;
                }

                if(i != n / i) {
                    largeDivisors.add(n / i);
                }
            }
        }
        if(answer == 0) {
            int remain = k - count;
            if(remain <= largeDivisors.size()) {
                answer = largeDivisors.get(largeDivisors.size() - remain);
            }
        }
        System.out.println(answer);
        br.close();
    }
}
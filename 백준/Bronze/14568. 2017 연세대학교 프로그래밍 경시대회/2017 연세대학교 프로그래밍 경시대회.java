import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int answer = 0;

        for (int i = 1; i <= n / 2; i++) {
            int sum = n - (2 * i);

            if (sum >= 4) {
                answer += (sum - 2) / 2;
            }
        }

        System.out.println(answer);
    }
}
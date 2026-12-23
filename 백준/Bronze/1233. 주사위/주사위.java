import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());


        int s1 = Integer.parseInt(st.nextToken());
        int s2 = Integer.parseInt(st.nextToken());
        int s3 = Integer.parseInt(st.nextToken());
        int maxSum = s1 + s2 + s3;
        int[] answer = new int[maxSum + 1];
        for(int i = 1; i <= s1; i++) {
            for(int j = 1; j <= s2; j++) {
                for(int k = 1; k <= s3; k++) {
                    int temp = i + j + k;
                    answer[temp]++;
                }
            }
        }
        int res = 0;
        int maxCount = 0;
        for(int i = 1; i <= maxSum; i++) {
            if(answer[i] > maxCount) {
                maxCount = answer[i];
                res = i;
            }
        }
        System.out.println(res);
    }
}
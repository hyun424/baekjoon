import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int ans = 0;
        int sum = n + m;
        int n1 = n / 2;
        int m1 = m;

        if(n1 > m1){
            ans = m1;
            sum = sum - (3 * m);
            while(sum < k){
                sum += 3;
                ans--;
            }
        }else{
            ans = n1;
            sum = sum - (3 * n1);
            while(sum < k){
                sum += 3;
                ans--;
            }
        }

        System.out.println(ans);
    }
}
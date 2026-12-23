import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());
        int w = Integer.parseInt(st.nextToken());
        int sum = b * n;
        int[] answer = new int[2];
        int temp = 0;
        for(int i = 1; i < n; i++){
            sum = sum + a - b;
            if(sum == w){
                answer[0] = i;
                answer[1] = n - i;
                temp++;
            }
        }
        if(answer[0] == 0 && answer[1] == 0 || temp > 1){
            System.out.println("-1");
        }else{
            System.out.println(answer[0] + " " + answer[1]);
        }
    }
}

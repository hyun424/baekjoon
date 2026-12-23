import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());

        boolean[] num  = new boolean[n + 1];
        num[0] = true;
        for (int i = 1; i <= n / a; i++) {
            num[i * a] = true;
        }
        for (int i = 1; i <= n / b; i++) {
            num[i * b] = true;
        }
        for (int i = 1; i <= n / c; i++) {
            num[i * c] = true;
        }
        for(int i = 1; i <= n; i++) {
            if(
                    ((i - a) >= 0 && num[i - a]) ||
                    ((i - b) >= 0 && num[i - b]) ||
                    ((i - c) >= 0 && num[i - c])){

                num[i] = true;
            }
        }
        if(num[n]){
            System.out.println("1");
        }else{
            System.out.println("0");
        }
    }
}

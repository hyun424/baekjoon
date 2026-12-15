import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n  = Integer.parseInt(br.readLine());
        int[] num =  new int[500];
        for(int i = 1; i <= 500; i++){
            num[i - 1] = i * i;
        }
        int answer = 0;
        for(int i = 0; i < 500; i++){
            for(int j = i; j < 500; j++){
                if(num[j] - num[i] == n){
                    answer++;
                }
                if(num[j] - num[i] > n){
                    break;
                }

            }
        }
        System.out.println(answer);
    }
}
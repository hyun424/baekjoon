import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        int n = (Integer.parseInt(br.readLine()) / 100) * 100;
        int f = Integer.parseInt(br.readLine());

        for(int i = 0; i < 100; i++){
            if((n + i) % f == 0){
                if(i < 10){
                    System.out.println("0" + i);
                }else{
                    System.out.println(i);
                }
                break;
            }
        }
    }
}
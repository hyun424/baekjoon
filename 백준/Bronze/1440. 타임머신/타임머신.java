import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] time =  br.readLine().split(":");
        int a = Integer.parseInt(time[0]);
        int b = Integer.parseInt(time[1]);
        int c = Integer.parseInt(time[2]);
        int temp = 0;
        int flag = 0;
        for(int i = 0; i < 3; i++){
            int num = Integer.parseInt(time[i]);
            if(num >= 60){;
                flag = 1;
                break;
            }
            if (num > 0 && num <= 12) {
                temp++;
            }
        }
        if(flag == 0){
            System.out.println(temp * 2);
        }else{
            System.out.println(0);
        }

    }
}

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        String firstLine = br.readLine();
        String secondLine = br.readLine();
        String thirdLine = br.readLine();
        int answer = 0;
        HashMap<String, Integer> color1 = new HashMap<>();
        color1.put("black", 0);
        color1.put("brown", 1);
        color1.put("red", 2);
        color1.put("orange", 3);
        color1.put("yellow", 4);
        color1.put("green", 5);
        color1.put("blue", 6);
        color1.put("violet", 7);
        color1.put("grey", 8);
        color1.put("white", 9);

        HashMap<String, String> color2 = new HashMap<>();
        color2.put("black", "");
        color2.put("brown", "0");
        color2.put("red", "00");
        color2.put("orange", "000");
        color2.put("yellow", "0000");
        color2.put("green", "00000");
        color2.put("blue", "000000");
        color2.put("violet", "0000000");
        color2.put("grey", "00000000");
        color2.put("white", "000000000");

        answer = (color1.get(firstLine) * 10 + color1.get(secondLine));
        if(answer == 0){
            System.out.println(0);
        }else {
            System.out.println(answer + color2.get(thirdLine));
        }
    }
}
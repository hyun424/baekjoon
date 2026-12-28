import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine());
            int[] dist = new int[n - 1];
            int[] price = new int[n];
            StringTokenizer st = new StringTokenizer(br.readLine());
            for(int i = 0; i < (n - 1); i++){
                dist[i] = Integer.parseInt(st.nextToken());
            }
            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < n; i++){
                price[i] = Integer.parseInt(st.nextToken());
            }
        Deque <Integer> stack = new ArrayDeque<>();
        stack.offerFirst(price[0]);
        long answer = 0;
        for(int i = 1; i < n; i++){
            answer += (long)stack.peekLast() * (long)dist[i - 1];
            while(!stack.isEmpty() && stack.peekLast() > price[i]){
                stack.pollLast();
            }
            if(stack.isEmpty() || stack.peekLast() > price[i]){
                stack.offerLast(price[i]);
            }

        }
    System.out.println(answer);

    }
}
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader (new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int l = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int[] list = new int[n];
        int[] answer = new int[n];

        Deque<Integer> deque = new ArrayDeque<>();

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++) {
            list[i] = Integer.parseInt(st.nextToken());
            while(!deque.isEmpty() && deque.peekFirst() <= i - l){
                deque.pollFirst();
            }
            while(!deque.isEmpty() && list[deque.peekLast()] >= list[i]){
                deque.pollLast();
            }
            deque.offerLast(i);
            sb.append(list[deque.peekFirst()]).append(" ");


        }
        System.out.println(sb);
    }
}
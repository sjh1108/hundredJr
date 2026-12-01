import java.io.*;
import java.util.*;

public class Main {

    private static final int MAX_SIZE = 100_001;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        
        int[] preSum = new int[MAX_SIZE];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            preSum[Integer.parseInt(st.nextToken())]++;
        }
        for(int i = 1; i < MAX_SIZE; i++){
            preSum[i] += preSum[i-1];
        }

        long win, lose = 0L, draw = 0L;
        
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < M; i++){
            int arc = Integer.parseInt(st.nextToken());

            lose += preSum[arc - 1];
            draw += preSum[arc] - preSum[arc - 1];
        }

        win = (long)N * M - lose - draw;
        System.out.println(win + " " + lose + " " + draw);
    }
}
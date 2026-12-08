import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();
        while(T-- > 0){
            int N = Integer.parseInt(br.readLine());

            int[] arr = new int[N+1];
            for(int i = 1; i <= N; i++){
                arr[i] = Integer.parseInt(br.readLine());
            }

            boolean flag = false;
            int cnt = 0;
            int nxt = 1;
            while(cnt < N){
                nxt = arr[nxt];
                cnt++;
                if(nxt == N){
                    flag = true;
                    break;
                }
            }

            sb.append(flag ? cnt : 0);
            sb.append('\n');
        }
        System.out.println(sb);
    }
}
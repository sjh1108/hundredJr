import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int P = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        int[] arr = new int[20];
        for(int p = 1; p <= P; p++){
            sb.append(p).append(" ");
            st = new StringTokenizer(br.readLine());

            st.nextToken();
            for(int i = 0; i < 20; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }

            int cnt = 0;
            for (int i = 0; i < 20; i++) {
                for (int j = 0; j < i; j++) {
                    if (arr[j] > arr[i]) cnt++;
                }
            }

            sb.append(cnt);
            sb.append('\n');
        }
        System.out.println(sb);
    }
}
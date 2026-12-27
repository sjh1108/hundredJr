import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        long K = Long.parseLong(st.nextToken());

        st = new StringTokenizer(br.readLine());
        long[] arr = new long[N];
        for(int i = 0; i < N; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        for(int i = 0; i < N; i++){
            K -= arr[i];
            if(K < 0){
                System.out.println(i + 1);
                return;
            }
        }

        for(int i = N - 1; i >= 0; i--){
            K -= arr[i];
            if(K < 0){
                System.out.println(i + 1);
                return;
            }
        }
    }
}
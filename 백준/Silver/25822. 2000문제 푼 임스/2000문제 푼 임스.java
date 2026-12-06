import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        double m = Double.parseDouble(br.readLine());
        int c = 0;
        if(m >= 1.98) c = 2;
        else if(m >= 0.99) c = 1;
        
        int N = Integer.parseInt(br.readLine());

        int max = 0;
        int[] arr = new int[N+1];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 1; i <= N; i++){
            arr[i] = Integer.parseInt(st.nextToken());
            max = Math.max(max, arr[i]);
        }

        int r = 0;
        int cnt = 0;
        int day = 0;
        for(int l = 1; l <= N; l++){
            while(r + 1 <= N && cnt <= c){
                if(cnt == c && arr[r+1] == 0) break;
                else{
                    if(arr[r+1] == 0) cnt++;
                    r++;
                }
            }

            if(arr[l] == 0) cnt--;
            day = Math.max(day, r-l+1);
        }

        System.out.println(day);
        System.out.println(max);
    }
}
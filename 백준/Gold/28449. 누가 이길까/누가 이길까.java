import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[] hi = new int[N];
        int[] arc = new int[M];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            hi[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(hi);
        
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < M; i++){
            arc[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(arc);

        long WINH = 0L;
        long WINA = 0L;
        long DRAW = 0L;
        for(int i = 0; i < N; i++){
            int h = hi[i];

            int drawStart = M;
            int drawEnd = -1;

            int left = 0;
            int right = M-1;
            while(left <= right){
                int mid = (left + right) / 2;

                if(arc[mid] >= h){
                    drawStart = mid;
                    right = mid-1;
                } else{
                    left = mid+1;
                }
            }

            left = Math.max(0, drawStart-1);
            right = M-1;
            while(left <= right){
                int mid = (left + right) / 2;
                
                if(arc[mid] <= h){
                    drawEnd = mid;
                    left = mid + 1;
                } else{
                    right = mid - 1;
                }
            }

            WINH += drawStart;
            WINA += M - drawEnd - 1;
            DRAW += drawEnd - drawStart + 1;
        }

        System.out.println(WINH + " " + WINA + " " + DRAW);
    }
}
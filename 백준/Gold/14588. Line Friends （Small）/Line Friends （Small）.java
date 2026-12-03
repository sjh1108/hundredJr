import java.io.*;
import java.util.*;

class Main {
    private static final int CAP = 10000;
    private static int[][] line;
    private static int[][] friendMap;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        line = new int[N+1][2];
        StringTokenizer st;
        for(int i = 1; i <= N; i++){
            st = new StringTokenizer(br.readLine());
            int l = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());

            line[i][0] = l; line[i][1] = r;
        }

        friendMap = new int[N+1][N+1];
        for(int[] arr: friendMap){
            Arrays.fill(arr, CAP);
        }

        for(int i = 1; i <= N; i++){
            for(int j = 1; j <= N; j++){
                if(isFriendly(i, j)){
                    friendMap[i][j] = friendMap[j][i] = 1;
                }
            }
        }

        for(int k = 1; k <= N; k++){
            for(int i = 1; i <= N; i++){
                if(i == k) continue;

                for(int j = 1; j <= N; j++){
                    if(i == j || j == k) continue;

                    friendMap[i][j] = friendMap[j][i]
                                    = Math.min(
                                        friendMap[i][j], 
                                        friendMap[i][k] + friendMap[k][j]
                                    );
                }
            }
        }

        int Q = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        while(Q-- > 0){
            st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            if(friendMap[a][b] == CAP) friendMap[a][b] = -1;
            sb.append(friendMap[a][b]);
            sb.append('\n');
        }

        System.out.println(sb);
    }

    private static boolean isFriendly(int i, int j){
        int li = line[i][0], ri = line[i][1];
        int lj = line[j][0], rj = line[j][1];

        if(li > rj || ri < lj) return false;

        return true;
        // // case 1
        // // --
        // //  --
        // if(li <= lj){
        //     if(lj <= ri){
        //         return true;
        //     }
        // }

        // // case 2
        // //  --
        // // --
        // if(li >= lj){
        //     if(li <= rj){
        //         return true;
        //     }
        // }

        // // case 3
        // // ---
        // //  -
        // if(li <= lj){
        //     if(rj <= ri){
        //         return true;
        //     }
        // }
        
        // // case 4
        // //  -
        // // ---
        // if(lj <= li){
        //     if(ri <= rj){
        //         return true;
        //     }
        // }

        // return false;
    }
}
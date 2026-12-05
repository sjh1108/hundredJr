import java.io.*;
import java.util.*;

class Main {
    private static int N, M;
    
    private static int x, y, d;
    private static int cnt;
    private static int[] dx = {-1, 0, 1, 0};
    private static int[] dy = {0, 1, 0, -1};

    private static int[][] map;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        x = Integer.parseInt(st.nextToken());
        y = Integer.parseInt(st.nextToken());
        d = Integer.parseInt(st.nextToken());
        
        map = new int[N][M];
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < M; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        cleaningLoop:
        while(true){
            // 현재 칸 청소
            if(isDirty(x, y)){
                clean(x, y);
            }

            // 반시계 방향으로 회전하며 청소되지 않은 빈 칸 찾기
            for(int i = 0; i < 4; i++){
                d = (d + 3) % 4;
                
                int nx = x + dx[d];
                int ny = y + dy[d];

                if(isNotMovable(nx, ny)) continue;

                if(isDirty(nx, ny)){
                    x = nx;
                    y = ny;

                    continue cleaningLoop;
                }
            }

            // 회전 중 빈칸 없는 경우 후진, 후진 불가 시 정지
            int nx = x - dx[d];
            int ny = y - dy[d];

            if(isNotMovable(nx, ny)) break;
            x = nx;
            y = ny;
        }

        System.out.println(cnt);
    }

    private static boolean isDirty(int x, int y){
        return map[x][y] == 0;
    }

    private static void clean(int x, int y){
        map[x][y] = -1;
        cnt++;
    }

    private static boolean isNotMovable(int x, int y){
        return x < 0 || x >= N || y < 0 || y >= M || map[x][y] == 1;
    }
}
import java.io.*;
import java.util.*;

class Main {
    private static final int MAX = 100_001;
    private static final int MOD = 1_000_000_009;
    public static void main(String[] args) throws IOException {
        long[][] dp = new long[MAX][4];
        dp[1][1] = 1;
        dp[2][2] = 1;
        dp[3][1] = 1;
        dp[3][2] = 1;
        dp[3][3] = 1;

        for(int i = 4; i < MAX; i++){
            dp[i][1] = (dp[i-1][2] + dp[i-1][3]) % MOD;
            dp[i][2] = (dp[i-2][1] + dp[i-2][3]) % MOD;
            dp[i][3] = (dp[i-3][1] + dp[i-3][2]) % MOD;
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int T = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        while(T-- > 0){
            int q = Integer.parseInt(br.readLine());

            long ans = (dp[q][1] + dp[q][2] + dp[q][3]) % MOD;
            sb.append(ans).append('\n');
        }

        System.out.println(sb);
    }
}
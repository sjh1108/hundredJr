import java.io.*;
import java.util.*;

public class Main {
    private static int N, K, X;

    private static boolean[][] dp;

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        X = Integer.parseInt(st.nextToken());

        int[] arr = new int[N];
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());
            arr[i] = Integer.parseInt(st.nextToken());
        }

        dp = new boolean[K+1][X*K+1];

        for(int p: arr){
            knapsack(p, K, X);
        }

        int ans = 0;
        for(int i = 0; i <= X*K; i++){
            if(dp[K][i]){
                ans = Math.max(ans, i*(X*K - i));
            }
        }
        System.out.println(ans);
    }

    private static void knapsack(int p, int K, int X) {
		for(int i = K-1; i >= 1; i--) {
			for(int j = X*K; j >= p; j--) {
				dp[i+1][j] = dp[i+1][j] || dp[i][j-p];
			}
		}
		
		dp[1][p] = true;
	}
}

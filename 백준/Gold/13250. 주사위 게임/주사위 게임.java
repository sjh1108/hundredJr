import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        double[] dp = new double[N + 1];

        for (int i = 1; i <= N; i++) {
            double sum = 0.0;
            for (int k = 1; k <= 6; k++) {
                if (i - k > 0) {
                    sum += dp[i - k];
                }
            }
            dp[i] = 1 + sum / 6;
        }

        System.out.println(dp[N]);
    }
}
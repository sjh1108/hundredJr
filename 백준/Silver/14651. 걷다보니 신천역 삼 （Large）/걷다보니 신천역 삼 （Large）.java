import java.io.*;
import java.util.*;

class Main {
    private static final long MOD = 1_000_000_009;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        if(N == 1){
            System.out.println(0);
            return;
        }

        long ans = 2 % MOD;
        for(int i = 3; i <= N; i++){
            ans = (ans * 3) % MOD;
        }

        System.out.println(ans);
    }
}
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim());

        for (int tc = 0; tc < T; tc++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());

            long X = readNumber(br, M);
            long Y = readNumber(br, M);

            int[] wheel = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < N; i++) {
                wheel[i] = Integer.parseInt(st.nextToken());
            }

            int count = 0;
            for (int i = 0; i < N; i++) {
                long z = 0;
                for (int k = 0; k < M; k++) {
                    z = z * 10 + wheel[(i + k) % N];
                }
                if (X <= z && z <= Y) {
                    count++;
                }
            }
            sb.append(count).append('\n');
        }

        System.out.print(sb);
    }

    private static long readNumber(BufferedReader br, int length) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        long value = 0;
        for (int i = 0; i < length; i++) {
            value = value * 10 + Integer.parseInt(st.nextToken());
        }
        return value;
    }
}

import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        long n = Long.parseLong(st.nextToken());
        long k = Long.parseLong(st.nextToken());

        long left = 0;
        long right = n / 2;

        while (left <= right) {
            long mid = left + (right - left) / 2;
            long row = mid + 1;
            long col = n - mid + 1;

            if (row > k / col) {
                right = mid - 1;
                continue;
            }

            long pieces = row * col;
            if (pieces == k) {
                System.out.println("YES");
                return;
            } else if (pieces < k) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println("NO");
    }
}
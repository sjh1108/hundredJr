import java.io.*;
import java.util.*;

public class Main {
    private static int[] cnt = {3, 2, 1, 2, 3, 3, 2, 3, 3, 2, 2, 1, 2, 2, 1, 2, 2, 2, 1, 2, 1, 1, 1, 2, 2, 1};
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        char[] A = br.readLine().toCharArray();
        char[] B = br.readLine().toCharArray();
        
        int[] a = new int[A.length];
        for(int i = 0; i < A.length; i++){
            a[i] = cnt[A[i] - 'A'];
        }
        int[] b = new int[B.length];
        for(int i = 0; i < A.length; i++){
            b[i] = cnt[B[i] - 'A'];
        }

        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0; i < A.length; i++){
            q.add(a[i]);
            q.add(b[i]);
        }

        int size = q.size();
        while(size > 2){
            int prev = q.poll();
            for (int i = 0; i < size - 1; i++) {
                int cur = q.poll();
                q.add((prev + cur) % 10);
                prev = cur;
            }
            size = q.size();
        }

        System.out.println(q.poll() + "" + q.poll());
    }
}

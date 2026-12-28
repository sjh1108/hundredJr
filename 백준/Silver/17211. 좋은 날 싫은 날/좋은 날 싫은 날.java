import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int feel = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        final double gg = Double.parseDouble(st.nextToken());
        final double gb = Double.parseDouble(st.nextToken());
        final double bg = Double.parseDouble(st.nextToken());
        final double bb = Double.parseDouble(st.nextToken());

        double good = feel == 0 ? gg : bg;
        double bad = feel == 0 ? gb : bb;

        for(int i = 1; i < N; i++){
            double ng = (good * gg) + (bad * bg);
            double nb = (good * gb) + (bad * bb);

            good = ng;
            bad = nb;
        }
        
        System.out.println((int)(good * 1000));
        System.out.println((int)(bad * 1000));
    }
}
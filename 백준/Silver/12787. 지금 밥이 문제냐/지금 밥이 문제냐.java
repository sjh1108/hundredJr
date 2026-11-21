import java.io.*;
import java.util.*;
import java.math.*;

class Main {
    public static void main(String[] args) throws IOException {
        // 코드 작성
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;

        StringBuilder sb = new StringBuilder();
        while(T-- > 0){
            st = new StringTokenizer(br.readLine());

            String cmd = st.nextToken();
            String input = st.nextToken();
            BigInteger ans;
            StringBuilder tmp = new StringBuilder();
            switch(cmd){
                case "1":
                    st = new StringTokenizer(input, ".");
                    for(int i = 0; i < 8; i++){
                        String str = String.format("%8s", Integer.toBinaryString(Integer.parseInt(st.nextToken())))
                                           .replace(' ', '0');
                        tmp.append(str);
                    }

                    ans = new BigInteger(tmp.toString(), 2);
                    sb.append(ans);
                    break;

                case "2":
                    ans = new BigInteger(input);
                    String str = String.format("%64s", ans.toString(2))
                                       .replace(' ', '0');

                    for(int i = 0; i < 8; i++){
                        sb.append(Integer.parseInt(str.substring(i*8, (i+1)*8), 2));
                        if(i < 7) sb.append('.');
                    }
                    break;
            }

            sb.append('\n');
        }

        System.out.println(sb);
    }
}
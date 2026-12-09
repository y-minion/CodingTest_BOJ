import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        int N = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int[] dict = new int[30]; //알파벳 개수 모르겠음 대충 30..?

            String a = st.nextToken();
            String b = st.nextToken();

            //비교 위한 초기화 작업
            char[] charArrayA = a.toCharArray();
            for (char c : charArrayA) {
                int idx = c - 'a'; // 위치 세팅
                dict[idx]++;
            }

            char[] charArrayB = b.toCharArray();
            if (charArrayA.length != charArrayB.length) {
                sb.append("Impossible").append("\n");
                
                continue;

            }

            boolean isDone = false;
            for (char c : charArrayB) {
                int idx = c - 'a';
                int res = dict[idx];
                if(res == 0) {
                    sb.append("Impossible");
                    isDone = true;
                    break;
                }
                dict[idx]--;
            }
            if(!isDone)sb.append("Possible");

            sb.append("\n");


        }

        System.out.println(sb);


    }

}



import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        // 1. 입력 처리
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int X = Integer.parseInt(st.nextToken());

        int[] arr = new int[N];
        StringTokenizer st2 = new StringTokenizer(br.readLine());


        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++) {
            int tmp = Integer.parseInt(st2.nextToken());
            if(tmp < X) sb.append(tmp).append(" ");
        }

        System.out.println(sb);



    }

}

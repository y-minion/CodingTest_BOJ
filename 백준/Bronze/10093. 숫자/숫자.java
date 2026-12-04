import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        StringTokenizer st = new StringTokenizer(br.readLine());


        long a = Long.parseLong(st.nextToken());
        long b = Long.parseLong(st.nextToken());

        int cnt = 0;

        StringBuilder sb = new StringBuilder();
        for (long i = Math.min(a, b) + 1L; i < Math.max(a, b); i++) {
            cnt++;
            sb.append(i).append(" ");

        }

        System.out.println(cnt);
        System.out.println(sb);

    }






    }



import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());

        int sumY = 0;
        int sumM = 0;


        for (int i = 0; i < N; i++) {
            int cs = Integer.parseInt(st.nextToken());

            sumY += (cs / 30 + 1) * 10;
            sumM += (cs / 60 + 1) * 15;
        }

        if (sumM == sumY) {
            sb.append("Y M ").append(sumY);
        } else if (sumM < sumY) {
            sb.append("M ").append(sumM);
        }else{
            sb.append("Y ").append(sumY);
        }

        System.out.println(sb);
        

    }






    }



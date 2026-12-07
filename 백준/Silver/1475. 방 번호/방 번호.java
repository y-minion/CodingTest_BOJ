import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        int roomN = Integer.parseInt(br.readLine());
        int[] curSet = new int[10];

        for (int i = roomN; i > 0; i /= 10) {
            int n = i % 10;
            if(n == 9) n = 6;

            curSet[n]++;
        }


        int totalSet = 0;
        for (int j = 0; j < 10; j++) {
            int curCnt = curSet[j];
            if (j == 6) {
                if (curSet[6] % 2 == 0) {
                    curCnt /= 2;

                }else{
                    curCnt = curCnt / 2 + 1;
                }

            }
            if(totalSet < curCnt) totalSet = curCnt;
        }

        System.out.println(totalSet);

    }




}



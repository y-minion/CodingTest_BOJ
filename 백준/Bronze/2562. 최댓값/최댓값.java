import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );
        StringBuilder sb = new StringBuilder();

        int max = -1 ;
        int maxIdx = -1;

        // 인덱스 + 1 나중에 하기

        for (int i = 0; i < 9; i++) {
            int num = Integer.parseInt(br.readLine());
            if (max < num) {
                maxIdx = i + 1;
                max = num;
            }

        }

        System.out.println(max);
        System.out.println(maxIdx);





    }






    }



import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );
        StringBuilder sb = new StringBuilder();


        char[] arr = br.readLine().toCharArray();


        int[] resArr = new int[26];

        for (char n : arr) {
            int i = n - 'a';
            int cnt = resArr[i];
            resArr[i] = cnt + 1;
        }

        for (int cnt : resArr) {
            sb.append(cnt).append(" ");
        }
        System.out.println(sb);
        




    }





}



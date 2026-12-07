import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );
        int[] cntArr = new int[10];
        int mul = 1;

        for (int i = 0; i < 3; i++) {
            mul *= Integer.parseInt(br.readLine());
        }

        for (int i = mul; i > 0; i /= 10) {
            cntArr[i % 10]++;
        }

        for (int num : cntArr) {
            System.out.println(num);

        }



    }




}



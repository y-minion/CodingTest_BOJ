import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        StringBuilder sb = new StringBuilder();


        int sum = 0;
        int resN = -1;

        //7개 고정
        for (int i = 0; i < 7; i++) {
            int n = Integer.parseInt(br.readLine());
            if(n%2 != 0){
                sum += n;
                if(resN == -1){
                    resN = n;
                }else{
                    if(resN > n){
                        resN = n;
                    }
                }

            }

        }

        if(resN == -1){
            sb.append(-1);
        }else{
            sb.append(sum).append("\n").append(resN);

        }

        System.out.println(sb);
        
        


    }




    }



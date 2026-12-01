import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        StringBuilder sb = new StringBuilder();


        for (int i = 0; i < 3; i++) {
            HashMap<Integer, Integer> map = new HashMap<>();
            StringTokenizer st = new StringTokenizer(br.readLine());

            for (int j = 0; j < 4; j++) {
                map.merge(Integer.parseInt(st.nextToken()), 1, (oldVal, newVal) -> oldVal + newVal);
            }
            int res = map.getOrDefault(0, 0);

            if(res == 1){
                sb.append("A");
            } else if (res == 2) {
                sb.append("B");
            } else if (res == 3) {
                sb.append("C");
            } else if (res == 4) {
                sb.append("D");
            }else{
                sb.append("E");
            }
            sb.append("\n");

        }

        System.out.println(sb);
        
        


    }




    }



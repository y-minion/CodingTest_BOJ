import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        Set<Integer> set = new HashSet<>();
        int duplicateNum = 0;


        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < 3; i++) {
            int num = Integer.parseInt(st.nextToken());
            int bef = set.size();
            set.add(num);
            int aft = set.size();

            if(bef == aft) duplicateNum = num;
        }

        int res = 0;
        if(set.size() == 1){
            res = 10000 + duplicateNum * 1000;

        } else if (set.size() == 2) {
            res = 1000 + duplicateNum * 100;

        }else{
            Integer max = Collections.max(set);
            res = (int)max * 100;
        }

        System.out.println(res);


    }




    }



import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        ArrayList<Integer> list = new ArrayList<>();
        int sum = 0;

        for (int i = 0; i < 5; i++) {
            int n = Integer.parseInt(br.readLine());
            sum += n;
            if (list.isEmpty()) {
                list.add(n);
                continue;
            }
            for (int j = 0; j < list.size(); j++) {
                int curN = list.get(j);
                if(curN > n){
                    list.add(j, n);
                    break;
                }
                if (j == list.size() - 1) {
                    list.add(n);
                    break;
                }
            }

        }

        System.out.println(sum / 5);
        System.out.println(list.get(2));




    }




    }



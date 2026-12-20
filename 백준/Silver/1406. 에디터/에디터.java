import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );



        String str = br.readLine();

        String[] split = str.split("");
        LinkedList<String> strings = new LinkedList<>(Arrays.asList(split));

        //이터레이터 초기화
        ListIterator<String> it = strings.listIterator(strings.size());

        int M = Integer.parseInt(br.readLine());

        for (int i = 0; i < M; i++) {

            String[] s = br.readLine().split(" ");

            if(s[0].equals("P")){
                it.add(s[1]);

            }else{
                if(s[0].equals("L")){
                    if(!it.hasPrevious()) continue;
                    it.previous();
                } else if (s[0].equals("D")) {
                    if(!it.hasNext()) continue;
                    it.next();
                }else{
                    if(!it.hasPrevious()) continue;
                    it.previous();
                    it.remove();
                }
            }


        }

        StringBuilder sb = new StringBuilder();

        for (String string : strings) {
            sb.append(string);
        }

        System.out.println(sb);


    }

}



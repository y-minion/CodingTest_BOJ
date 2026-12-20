import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        // 첫쨰줄에 테케 개수 -> N
        // 커서 왼쪽 이동 : <
        // 커서 오른쪽 이동 : >
        // 커서 왼쪽 삭제 : -
        // 경계 조건 고려하기 :
        //  커서가 문자열의 좌우 끝에 위치하면 이동할 수 없다.
        //  추가로 삭제시 커서 왼쪽에 문자가 없다면 삭제 할 수 없다,

        int N = Integer.parseInt(br.readLine());


        for (int i = 0; i < N; i++) {
            String str = br.readLine();
            String[] strings = str.split("");
            StringBuilder sb = new StringBuilder();


            LinkedList<String> list = new LinkedList<>();
            ListIterator<String> it = list.listIterator();
            for (String string : strings) {
                if(string.equals("<")){
                    if(!it.hasPrevious()) continue;
                    it.previous();
                } else if (string.equals(">")) {
                    if(!it.hasNext()) continue;
                    it.next();
                } else if (string.equals("-")) {
                    if(!it.hasPrevious()) continue;
                    it.previous();
                    it.remove();
                }else{
                    it.add(string);
                }
            }

            for (String s : list) {
                sb.append(s);
            }
            System.out.println(sb);


        }


    }
}



import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        // 오름차순정렬로 풀이해보자.

        StringTokenizer st = new StringTokenizer(br.readLine());

        ArrayList<Integer> list = new ArrayList<>();

        int size = 0; // 리스트의 사이즈

        //입력만큼 반복
        for (int i = 0; i < 3; i++) {
            int flag = 0;
            int n = Integer.parseInt(st.nextToken());
            if(size == 0 ){
                list.add(n);
                size++;
                continue;
            }
            // 결과 리스트 정렬 로직
            // 제일 앞에 있는 요소가 제일 작은지만 확인. 나머지는 비교하지 않는다. 작으면 밀어내기.
            for (int j = 0; j < size; j++) {
                if(list.get(j) > n) {
                    list.add(j, n);
                    size++;
                    flag = 1;
                    break;
                }

            }

            if(flag == 0) {
                list.add(n);
                size++;
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < size; i++) {
            sb.append(list.get(i)).append(" ");
        }

        System.out.println(sb);


    }




    }



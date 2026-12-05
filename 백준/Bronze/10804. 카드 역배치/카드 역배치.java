import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );
        StringBuilder sb = new StringBuilder();

        // 카드는 기본적으로 1~20까지의 오름차순 정렬된 상태로 제공. -> 직접 리스트로 생성해야함.
        // 각 줄마다 내림차순으로 정렬해야할 구간 제공
        // 라인은 10줄로 고정 -> fori 10 반복.... 10번 역정렬
        // 출력은 각 카드마다 공백으로 (리스트 반복문)

        ArrayList<Integer> cards = new ArrayList<>();

        //카드 초기화
        for (int i = 0; i < 20; i++) {
            cards.add(i + 1);
        }

        for (int i = 0; i < 10; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int startIdx = Integer.parseInt(st.nextToken()) - 1;
            int endIdx = Integer.parseInt(st.nextToken()) - 1;


            Collections.reverse(cards.subList(startIdx, endIdx + 1));
        }

        for (Integer card : cards) {
            sb.append(card).append(" ");
        }

        System.out.println(sb);


    }






    }



import java.io.*;
import java.util.*;

public class Main {


    // 요세푸스
    // N명의 사람이 원을 이루면서 앉아있음.
    // 양의 정수 K가 주어짐.
    // 순서대로 K번째 사람을 제거.
    // K번째 사람이 죽으면 남은 사람으로 원 이루어 이 과정을 반복. -> N명의 사람이 모두 죽을떄까지 반복.
    // 이 과정에서 원에서 사람들이 제거되는 순서를 (N, K) 요세푸스 순열이라고 한다.

    // 자료구조는 기존의 리스트 구조에서 반복해서 제거된 후 제거된 위치부터 다시 제거되야 하므로 LinkedList로 선정.
    // 제거된 자리를 기억해야한다...
    // 링크드 리스트는 단방향인데 요세푸스 문제는 반복되는 구조가 필요하다.
    //  -> 반복되도록 만드는 장치 필요 : 카운트(cnt)변수 필요... 매 루프마다 초기화
    //  cnt가 K가 되면 kill실행.
    // 죽이면 cnt 초기화되고 다시 k가 될때까지 루프실행. --> N번 반복




    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());

        int K = Integer.parseInt(st.nextToken());

        StringBuilder sb = new StringBuilder();

        LinkedList<Integer> list = new LinkedList<>();

        ArrayList<Integer> al = new ArrayList<>();

        for (int i = 1; i < N + 1; i++) {
            list.add(i);
        }

        ListIterator<Integer> it = list.listIterator();
        sb.append("<");


        // 리스트가 빌때까지 반복
        while (!list.isEmpty()) {
            // K번 이동
            for (int i = 0; i < K; i++) {

                if(!it.hasNext()){
                    it = list.listIterator();

                }
                it.next();
            }


            //K번 이동 후 현재 focus된 노드 삭제

            //커서가 제일 앞인 경우...
            if(!it.hasPrevious()){
                it = list.listIterator(list.size());
            }
            al.add(it.previous());
            it.remove();

        }

        for (int i = 0; i < al.size(); i++) {
            sb.append(String.valueOf(al.get(i)));
            if (al.size() - 1 != i) {
                sb.append(", ");
            }

        }

        sb.append(">");

        System.out.println(sb);
        






    }
}



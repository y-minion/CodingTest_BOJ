import java.io.*;
import java.util.*;

public class Main {

    static List<Integer> resList = null;
    static List<Integer> list = new ArrayList<>();
    static int[] arr = new int[9];

    public static void main(String[] args) throws IOException {

        // 마지막 난쟁이 정렬용 리스트
        List<Integer> sortList = new ArrayList<>();


        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        for (int i = 0; i < 9; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        sol(-1, 0, 0);

        /*
        --> 오름차순 직접 구현
        ==> Collection의 sort 메서드 사용 가능
        //오름차순 정렬
        // 0. [준비] 새로운 sortList 추가.
        // 1. resList 순회하면서
        // 2. sortList의 앞에서부터 비교 (sortLsit 순회)
        // 2-1. 작으면 .add(idx,newNum), 루프 종료(break)  || 크면 다음 루프
        // 2-2. 마지막 까지 오면 그냥 .add로 삽입
        for (int i = 0; i < resList.size(); i++) {
            int isAdd = 0; // flag변수

            //초기 조건
            if (sortList.isEmpty()) {
                //아묻따 삽입 -> init 조건
                sortList.add(resList.get(i));
                continue;
            }
            for (int j = 0; j < sortList.size(); j++) {
                if (sortList.get(j) > resList.get(i)) {
                    sortList.add(j, resList.get(i));
                    isAdd = 1;
                    break;
                }
            }


            if (isAdd == 0) {
                sortList.add(resList.get(i));
            }

        }
        */

        Collections.sort(resList);

        for (Integer integer : resList) {
            System.out.println(integer);

        }


    }

    public static void sol(int startIdx, int depth, int sum) {
        if(depth == 7){
            if (sum == 100) {
                resList = new ArrayList<>(list); // 얕은 복사
            }
            return; // 탈출
        }
        for (int i = startIdx + 1; i < arr.length; i++) {
            list.add(arr[i]); // 작업 리스트에 난쟁이 일단 추가
            sol(i, depth + 1, sum + arr[i]);

            //백트래킹 로직 -> 현재 재귀단계에서 추가한 난쟁이 수거
            list.remove(list.size() - 1);
        }
    }




    }



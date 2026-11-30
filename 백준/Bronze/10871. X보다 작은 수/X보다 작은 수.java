
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        // 1. 입력 처리
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int X = Integer.parseInt(st.nextToken());

        int[] arr = new int[N];
        StringTokenizer st2 = new StringTokenizer(br.readLine());


        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st2.nextToken());
        }


        // 2. 알고리즘 수행
        sol(arr,X);

        // 3. 결과 출력

    }


    public static void sol(int[] arr, int num){
        ArrayList<Integer> arrayList = new ArrayList<>();
        for(int n : arr){
            if(n<num) arrayList.add(n);
        }

        StringBuilder sb = new StringBuilder();
        for (int j = 0; j < arrayList.size(); j++) {
            if(j != arrayList.size() - 1){
                sb.append(arrayList.get(j)).append(" ");
            }else{
                sb.append(arrayList.get(j));
            }


        }

        System.out.println(sb);
    }
}

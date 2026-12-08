import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        int n = Integer.parseInt(br.readLine());


        StringTokenizer st = new StringTokenizer(br.readLine());

        int[] dic = new int[1000001];
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            int a = Integer.parseInt(st.nextToken());
            dic[a] = 1;
            nums[i] = a;
        }
        int x = Integer.parseInt(br.readLine());


        int cnt = 0;
        for (int j = 0; j < n; j++) {
            int curNum = nums[j];
            int minusNum = x - curNum;
            if (minusNum < 0 || 100000 < minusNum || minusNum == curNum) {
                continue;
            }


            if (dic[x - curNum] == 1) {
                cnt++;
                dic[curNum] = 0; // 중복 카운팅 제거
            }
        }

        System.out.println(cnt);



    }

}



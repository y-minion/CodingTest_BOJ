import java.io.*;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[][] students = new int[2][7];
        for (int i = 0; i < N; i++) {
            StringTokenizer st1 = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st1.nextToken());
            int y = Integer.parseInt(st1.nextToken());
            students[s][y]++;

        }

        int res = 0;
        for (int[] row : students) {
            for (int n : row) {
                int curRoom = n / K;
                if(n%K != 0) curRoom++;
                res += curRoom;

            }
        }

        System.out.println(res);
        



    }

}



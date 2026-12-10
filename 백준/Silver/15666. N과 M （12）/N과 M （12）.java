import java.io.*;
import java.util.*;

public class Main {
    static int M;
    static int uniqueCount;
    static int[] numbers;
    static int[] selected;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();

        int N = fr.nextInt();
        M = fr.nextInt();

        numbers = new int[N];
        selected = new int[M];

        for(int i = 0; i < N; i++) {
            numbers[i] = fr.nextInt();
        }

        Arrays.sort(numbers);

        for(int i = 0; i < N; i++) {
            if(uniqueCount == 0 || numbers[uniqueCount - 1] != numbers[i]) {
                numbers[uniqueCount++] = numbers[i];
            }
        }

        dfs(0, 0);
        System.out.print(sb);
    }

    static void dfs(int depth, int start) {
        if(depth == M) {
            for(int i = 0; i < M; i++) {
                if(i > 0) {
                    sb.append(' ');
                }
                sb.append(selected[i]);
            }
            sb.append('\n');
            return;
        }

        for(int i = start; i < uniqueCount; i++) {
            selected[depth] = numbers[i];
            dfs(depth + 1, i);
        }
    }

    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int nextInt() throws IOException {
            while(st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            return Integer.parseInt(st.nextToken());
        }
    }
}
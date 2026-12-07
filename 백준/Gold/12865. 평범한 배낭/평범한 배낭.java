import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();

        int[] dp = new int[K+1];
        int[] cost = new int[N+1];
        int[] value = new int[N+1];

        for(int i=1; i<=N; i++) {
            cost[i] = sc.nextInt();
            value[i] = sc.nextInt();
        }

        int answer = 0;
        for(int i=1; i<=N; i++) {
            for(int j=K; j>=cost[i]; j--) {
              dp[j] = Math.max(dp[j-cost[i]]+value[i], dp[j]);
            }
        }
        
        System.out.println(dp[K]);
    }
}
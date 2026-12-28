import java.util.*;
import java.io.*;

/**
 * 
 */

public class Main {
    public static void main(String[] args) {
        FastReader fr = new FastReader();
        int N = fr.nextInt();
        long answer = 0;
        long[] arr = new long[N];
        for(int i=0; i<N; i++) {
            arr[i] = fr.nextLong();
            if(arr[i] != 0)
                answer += arr[i];
        }
        
        for(int i=0; i<N; i++) {
            if(arr[i] != 0)
                continue;

            int prev = (i-1 + N) % N;
            int next = (i+1 + N) % N;
            
            if(arr[prev]!=-1 && arr[next]!=-1) {
                answer++;
                arr[i] = -1;
            }
        }
        
        System.out.println(answer);
    }
    
    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        
        String next() {
            while(st==null || !st.hasMoreTokens()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch(Exception e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }
        
        int nextInt() {
            return Integer.parseInt(next());
        }
        
        long nextLong() {
            return Long.parseLong(next());
        }
    }
}
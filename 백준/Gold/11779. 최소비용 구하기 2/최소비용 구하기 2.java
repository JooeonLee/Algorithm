import java.io.*;
import java.util.*;

public class Main {
    static class Edge {
        int to;
        int cost;

        Edge(int to, int cost) {
            this.to = to;
            this.cost = cost;
        }
    }

    static class State {
        int city;
        int cost;
        ArrayList<Integer> path;

        State(int city, int cost, ArrayList<Integer> path) {
            this.city = city;
            this.cost = cost;
            this.path = path;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();

        int n = fr.nextInt();
        int m = fr.nextInt();

        List<List<Edge>> graph = new ArrayList<>(n + 1);
        for(int i=0; i<=n; i++) {
            graph.add(new ArrayList<>());
        }

        for(int i=0; i<m; i++) {
            int from = fr.nextInt();
            int to = fr.nextInt();
            int cost = fr.nextInt();
            graph.get(from).add(new Edge(to, cost));
        }

        int start = fr.nextInt();
        int end = fr.nextInt();

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0;

        PriorityQueue<State> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.cost, b.cost)
        );

        ArrayList<Integer> startPath = new ArrayList<>();
        startPath.add(start);
        pq.offer(new State(start, 0, startPath));

        while(!pq.isEmpty()) {
            State curr = pq.poll();

            if(curr.cost != dist[curr.city]) 
                continue;

            if(curr.city == end) {
                StringBuilder sb = new StringBuilder();
                sb.append(curr.cost).append('\n');
                sb.append(curr.path.size()).append('\n');

                for(int i=0; i<curr.path.size(); i++) {
                    if(i>0)
                        sb.append(' ');
                    sb.append(curr.path.get(i));
                }

                System.out.println(sb);
                return;
            }

            for(Edge edge : graph.get(curr.city)) {
                int nextCost = curr.cost + edge.cost;

                if(nextCost < dist[edge.to]) {
                    dist[edge.to] = nextCost;

                    ArrayList<Integer> nextPath = new ArrayList<>(curr.path);
                    nextPath.add(edge.to);

                    pq.offer(new State(edge.to, nextCost, nextPath));
                }
            }
        }
    }

    static class FastReader {
        private final BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));
        private StringTokenizer st;

        int nextInt() throws IOException {
            while(st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            return Integer.parseInt(st.nextToken());
        }
    }
}
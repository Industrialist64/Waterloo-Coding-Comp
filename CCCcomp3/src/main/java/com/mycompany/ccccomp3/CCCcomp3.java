import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();

        List<int[]>[] adj = new ArrayList[N + 1];
        for (int i = 1; i <= N; i++) adj[i] = new ArrayList<>();
        for (int i = 0; i < M; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            adj[a].add(new int[]{b, c});
            adj[b].add(new int[]{a, c});
        }

        long[] cost = new long[N + 1];
        Arrays.fill(cost, Long.MAX_VALUE);
        cost[1] = 0;

        TreeSet<Integer> set = new TreeSet<>((x, y) -> {
            if (cost[x] == cost[y]) return x - y;
            return Long.compare(cost[x], cost[y]);
        });
        set.add(1);

        while (!set.isEmpty()) {
            int u = set.pollFirst();
            if (u == N) break;


            for (int[] edge : adj[u]) {
                int v = edge[0];
                int c = edge[1];
                long newCost = cost[u] + Math.abs(c - cost[u]);

                if (newCost < cost[v]) {
                    set.remove(v);
                    cost[v] = newCost;
                    set.add(v);
                }
            }
        }

        System.out.println(cost[N]);
    }
}

import java.util.*;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();

        List<int[]>[] mapGraph = new ArrayList[N + 1];
        for (int i = 1; i <= N; i++) {
            mapGraph[i] = new ArrayList<>();
        }

        // tunnl read
        for (int i = 0; i < M; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            mapGraph[a].add(new int[]{b, c});
            mapGraph[b].add(new int[]{a, c});
        }

        // cost (max tmp 2000)
        int[][] cost = new int[N + 1][2001];
        for (int i = 1; i <= N; i++) {
            Arrays.fill(cost[i], Integer.MAX_VALUE);
        }

        // room 1, chill 0
        cost[1][0] = 0;


        Queue<int[]> que = new LinkedList<>();
        que.add(new int[]{1, 0});

        while (!que.isEmpty()) {
            int[] current = que.poll();
            int room = current[0];
            int chillingLevel = current[1];

            for (int[] edge : mapGraph[room]) {
                int nextRoom = edge[0];
                int requiredLevel = edge[1];

                // cost with chill
                int newCost = cost[room][chillingLevel] + Math.abs(chillingLevel - requiredLevel);

                // new cost better, update
                if (newCost < cost[nextRoom][requiredLevel]) {
                    cost[nextRoom][requiredLevel] = newCost;
                    que.add(new int[]{nextRoom, requiredLevel});
                }
            }
        }

        int costMin = Integer.MAX_VALUE;
        for (int level = 0; level <= 1000; level++) {
            if (cost[N][level] < costMin) {
                costMin = cost[N][level];
            }
        }

        System.out.println(costMin);
    }
}

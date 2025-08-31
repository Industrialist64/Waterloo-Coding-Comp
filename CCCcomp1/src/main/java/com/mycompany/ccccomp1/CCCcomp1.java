import java.util.*;
import java.io.*;

public class Main {
    static class Pen {
        int color;
        long prettiness;
        Pen(int color, long prettiness) {
            this.color = color;
            this.prettiness = prettiness;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());

        Pen[] pens = new Pen[N + 1];
        for (int i = 1; i <= N; i++) {
            st = new StringTokenizer(br.readLine());
            int color = Integer.parseInt(st.nextToken());
            long prettiness = Long.parseLong(st.nextToken());
            pens[i] = new Pen(color, prettiness);
        }

        TreeMap<Long, Integer>[] colorToPens = new TreeMap[M + 1];
        for (int i = 1; i <= M; i++) {
            colorToPens[i] = new TreeMap<>(Collections.reverseOrder());
        }

        for (int i = 1; i <= N; i++) {
            int color = pens[i].color;
            long prettiness = pens[i].prettiness;
            colorToPens[color].put(prettiness, colorToPens[color].getOrDefault(prettiness, 0) + 1);
        }

        TreeMap<Long, Integer> allPens = new TreeMap<>(Collections.reverseOrder());
        for (int i = 1; i <= M; i++) {
            if (!colorToPens[i].isEmpty()) {
                allPens.put(colorToPens[i].firstKey(), i);
            }
        }

        StringBuilder sb = new StringBuilder();
        long maxPrettiness = calculateMaxPrettiness(allPens, colorToPens);
        sb.append(maxPrettiness).append("\n");

        for (int q = 0; q < Q; q++) {
            st = new StringTokenizer(br.readLine());
            int type = Integer.parseInt(st.nextToken());
            int idx = Integer.parseInt(st.nextToken());
            int val = Integer.parseInt(st.nextToken());

            int oldColor = pens[idx].color;
            long oldPrettiness = pens[idx].prettiness;

            colorToPens[oldColor].put(oldPrettiness, colorToPens[oldColor].get(oldPrettiness) - 1);
            if (colorToPens[oldColor].get(oldPrettiness) == 0) {
                colorToPens[oldColor].remove(oldPrettiness);
            }

            if (type == 1) {
                pens[idx].color = val;
            } else {
                pens[idx].prettiness = val;
            }

            int newColor = pens[idx].color;
            long newPrettiness = pens[idx].prettiness;

            colorToPens[newColor].put(newPrettiness, colorToPens[newColor].getOrDefault(newPrettiness, 0) + 1);

            if (!colorToPens[oldColor].isEmpty()) {
                allPens.put(colorToPens[oldColor].firstKey(), oldColor);
            } else {
                allPens.remove(oldPrettiness);
            }

            if (!colorToPens[newColor].isEmpty()) {
                allPens.put(colorToPens[newColor].firstKey(), newColor);
            }

            maxPrettiness = calculateMaxPrettiness(allPens, colorToPens);
            sb.append(maxPrettiness).append("\n");
        }

        System.out.print(sb);
    }

    static long calculateMaxPrettiness(TreeMap<Long, Integer> allPens, TreeMap<Long, Integer>[] colorToPens) {
        long sum = 0;
        for (long key : allPens.keySet()) {
            sum += key;
            if (sum >= Long.MAX_VALUE) break;
        }

        long max = sum;
        for (int i = 1; i <= colorToPens.length - 1; i++) {
            if (colorToPens[i].size() >= 2) {
                long first = colorToPens[i].firstKey();
                long second = colorToPens[i].higherKey(first);
                long temp = sum - first + second;
                if (temp > max) {
                    max = temp;
                }
            }
        }
        return max;
    }
}
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int Q = sc.nextInt();

        //pen color
        int[] C = new int[N];
        
        //pen prettyness
        int[] P = new int[N];

        // Highest pretty
        int[] highest = new int[M + 1];
        int[] secondHighest = new int[M + 1];

        for (int i = 0; i < N; i++) {
            C[i] = sc.nextInt();
            P[i] = sc.nextInt();
            upClrMax(C[i], P[i], highest, secondHighest);
        }

        System.out.println(makePrittyest(highest, M));

        for (int q = 0; q < Q; q++) {
            int type = sc.nextInt();
            int i = sc.nextInt() - 1;

            if (type == 1) { 
                // Chng color
                int newColor = sc.nextInt();
                int oldColor = C[i];

                // Remove P[i] from track
                rmClrMax(oldColor, P[i], highest, secondHighest);

                // Change color
                C[i] = newColor;

                // Add P[i] to track
                upClrMax(newColor, P[i], highest, secondHighest);

            } else if (type == 2) { 
                int newP = sc.nextInt();
                int color = C[i];

                rmClrMax(color, P[i], highest, secondHighest);

                P[i] = newP;

                upClrMax(color, newP, highest, secondHighest);
            }

            System.out.println(makePrittyest(highest, M));
        }
    }

    // make prittyest
    public static int makePrittyest(int[] highest, int M) {
        int sum = 0;
        for (int i = 1; i <= M; i++) {
            sum += highest[i];
        }
        return sum;
    }

    // updates highest + second hicgest
    public static void upClrMax(int color, int prettiness, int[] highest, int[] secondHighest) {
        if (prettiness > highest[color]) {
            secondHighest[color] = highest[color];
            highest[color] = prettiness;
        } else if (prettiness > secondHighest[color]) {
            secondHighest[color] = prettiness;
        }
    }

    public static void rmClrMax(int color, int prettiness, int[] highest, int[] secondHighest) {
        if (highest[color] == prettiness) {
            highest[color] = secondHighest[color];
            secondHighest[color] = 0;
        } else if (secondHighest[color] == prettiness) {
            secondHighest[color] = 0;
        }
    }
}

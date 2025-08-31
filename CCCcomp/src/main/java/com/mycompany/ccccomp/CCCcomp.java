import java.util.*;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] input = sc.nextLine().split(" ");
        
        int A = Integer.parseInt(input[0]);
        int B = Integer.parseInt(input[1]);
        int X = Integer.parseInt(input[2]);
        int Y = Integer.parseInt(input[3]);

        int perimeter1 = 2 * (A + X + Math.max(B, Y));
        int perimeter2 = 2 * (Math.max(A, X) + B + Y);


        System.out.println(Math.min(perimeter1, perimeter2));

        sc.close(); 
    }
}

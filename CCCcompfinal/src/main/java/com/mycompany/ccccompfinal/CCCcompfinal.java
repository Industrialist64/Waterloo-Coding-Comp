
import java.util.*;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // S (input)
        String S = sc.nextLine();

        // c (need of input)
        long c = sc.nextLong();


        List<Character> chars = new ArrayList<>();
        List<Long> counts = new ArrayList<>();
        for (int i = 0; i < S.length();) {
            char charCon = S.charAt(i);
            i++;

            long count = 0;
            while (i < S.length() && Character.isDigit(S.charAt(i))) {
                count = count * 10 + (S.charAt(i) - '0');
                i++;
            }
            chars.add(charCon);
            counts.add(count);
        }
            long totalLength = 0;
            for (long count : counts) {
                totalLength += count;
            }

            long posit = c % totalLength;

           for (int i = 0; i < chars.size(); i++) {
            if (posit < counts.get(i)) {
                System.out.println(chars.get(i));
                return;
            }
            posit -= counts.get(i);
        }
    }
}

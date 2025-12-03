import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int score = 0;

        for (int i = 0; i < 3; i++) {
            String a = scanner.next();
            String b = scanner.next();

            int przeciwnik = a.charAt(0) - 'A';
            int ja = b.charAt(0) - 'X';

            int punktyFigury = ja + 1;
            int punktyRundy;

            if (ja == przeciwnik) punktyRundy = 3;
            else if ((ja - przeciwnik + 3) % 3 == 1) punktyRundy = 6;
            else punktyRundy = 0;

            score += punktyFigury + punktyRundy;
        }

        System.out.println(score);
    }
}

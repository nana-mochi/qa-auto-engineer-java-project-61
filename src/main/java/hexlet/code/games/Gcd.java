package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Gcd {
    private static final String RULE = "Find the greatest common divisor of given numbers.";

    public static void run() {
        String[][] roundsData = new String[Engine.ROUNDS_COUNT][2];
        Random random = new Random();

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int a = random.nextInt(100) + 1;
            int b = random.nextInt(100) + 1;

            roundsData[i][0] = a + " " + b;
            roundsData[i][1] = String.valueOf(gcd(a, b));
        }

        Engine.run(RULE, roundsData);
    }

    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}

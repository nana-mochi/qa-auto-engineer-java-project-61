package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Even {
    private static final String RULE = "Answer 'yes' if the number is even, otherwise answer 'no'.";

    public static void run() {
        String[][] roundsData = new String[Engine.ROUNDS_COUNT][2];
        Random random = new Random();

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int number = random.nextInt(100) + 1;
            roundsData[i][0] = String.valueOf(number);
            roundsData[i][1] = isEven(number) ? "yes" : "no";
        }

        Engine.run(RULE, roundsData);
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }
}

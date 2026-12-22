package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Prime {
    private static final String RULE =
            "Answer 'yes' if given number is prime. Otherwise answer 'no'.";

    public static void run() {
        String[][] roundsData = new String[Engine.ROUNDS_COUNT][2];
        Random random = new Random();

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int number = random.nextInt(100) + 1; // числа от 1 до 100
            roundsData[i][0] = String.valueOf(number);
            roundsData[i][1] = isPrime(number) ? "yes" : "no";
        }

        Engine.run(RULE, roundsData);
    }

    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}

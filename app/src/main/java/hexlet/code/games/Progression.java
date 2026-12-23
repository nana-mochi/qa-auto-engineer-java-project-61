package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Progression {
    private static final String RULE = "What number is missing in the progression?";
    private static final int MIN_LENGTH = 5;
    private static final int MAX_LENGTH = 10;

    public static void run() {
        String[][] roundsData = new String[Engine.ROUNDS_COUNT][2];
        Random random = new Random();

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int length = random.nextInt(MAX_LENGTH - MIN_LENGTH + 1) + MIN_LENGTH;
            int start = random.nextInt(50) + 1;
            int step = random.nextInt(10) + 1;
            int hiddenIndex = random.nextInt(length);

            int[] progression = generateProgression(start, step, length);
            int missingNumber = progression[hiddenIndex];

            StringBuilder question = new StringBuilder();
            for (int j = 0; j < length; j++) {
                if (j > 0) {
                    question.append(" ");
                }
                if (j == hiddenIndex) {
                    question.append("..");
                } else {
                    question.append(progression[j]);
                }
            }

            roundsData[i][0] = question.toString();
            roundsData[i][1] = String.valueOf(missingNumber);
        }

        Engine.run(RULE, roundsData);
    }

    public static int[] generateProgression(int start, int step, int length) {
        int[] progression = new int[length];
        for (int i = 0; i < length; i++) {
            progression[i] = start + i * step;
        }
        return progression;
    }
}

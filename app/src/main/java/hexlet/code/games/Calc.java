package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Calc {
    private static final String RULE = "What is the result of the expression?";
    private static final char[] OPERATORS = {'+', '-', '*'};

    public static void run() {
        String[][] roundsData = new String[Engine.ROUNDS_COUNT][2];
        Random random = new Random();

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int a = random.nextInt(20) + 1;
            int b = random.nextInt(20) + 1;
            char operator = OPERATORS[random.nextInt(OPERATORS.length)];

            int result = calculate(a, operator, b);

            roundsData[i][0] = a + " " + operator + " " + b;
            roundsData[i][1] = String.valueOf(result);
        }

        Engine.run(RULE, roundsData);
    }

    public static int calculate(int a, char operator, int b) {
        return switch (operator) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            default -> throw new IllegalArgumentException("Unknown operator: " + operator);
        };
    }
}

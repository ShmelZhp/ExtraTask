// Отвечает только за вывод сообщений пользователю
public class GameOutput {
    private final PositionMatcher positionMatcher;
    private static final int NUMBER_LENGTH = 4;

    // Внедряем зависимость через конструктор
    public GameOutput(PositionMatcher positionMatcher) {
        this.positionMatcher = positionMatcher;
    }

    public void showWelcomeMessage() {
        System.out.println("Добро пожаловать в игру 'Быки и Коровы'!\n");
        System.out.println("Если на месте цифры будет \"Корова\", значит вы правильно угадали цифру в правильном месте");
        System.out.println("Если на месте цифры будет \"Бык\", значит цифра есть, но не на своем месте\n");
        System.out.println("Я загадал 4-значное число с неповторяющимися цифрами\n");
        System.out.println("Попробуйте угадать!");
    }

    public void showAttemptResult(String secret, String guess) {
        String[] display = positionMatcher.matchPositions(secret, guess);

        System.out.printf("%s %s %s %s%n",
                display[0], display[1], display[2], display[3]);
    }

    public void showInvalidInputMessage() {
        System.out.println("Ошибка! Введите 4-значное число (только цифры).");
    }

    public void showWinMessage(int attempts) {
        String attemptsWord = getAttemptsWord(attempts);
        System.out.printf("Поздравляю! Вы угадали число за %d %s!%n",
                attempts, attemptsWord);
    }

    private String getAttemptsWord(int count) {
        if (count == 1) {
            return "попытку";
        } else if (count >= 2 && count <= 4) {
            return "попытки";
        } else {
            return "попыток";
        }
    }

    public void showAttemptSummary(String secret, String guess, GameResult result) {
        System.out.printf("Попытка: %s → Быков: %d, Коров: %d%n",
                guess, result.getBulls(), result.getCows());

    }
}
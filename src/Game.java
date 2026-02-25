// Отвечает за общий ход игры
public class Game {
    private final NumberGenerator generator;
    private final UserInputReader inputReader;
    private final GuessChecker guessChecker;        // для подсчёта быков/коров
    private final PositionMatcher positionMatcher;  // для детального сравнения по позициям
    private final GameOutput gameOutput;
    private final GameStatistics statistics;
    private final GameRules gameRules;

    public Game() {
        this.generator = new NumberGenerator();
        this.inputReader = new UserInputReader();
        this.guessChecker = new GuessChecker();
        this.positionMatcher = new PositionMatcher();
        this.gameOutput = new GameOutput(positionMatcher); // передаём зависимость
        this.statistics = new GameStatistics();
        this.gameRules = new GameRules();
    }

    public void start() {
        String secretNumber = generator.generate();
        gameOutput.showWelcomeMessage();

        boolean isGameOver = false;
        while (!isGameOver) {
            String guess = inputReader.getUserGuess();

            if (!NumberValidator.isValid(guess)) {
                gameOutput.showInvalidInputMessage();
                continue;
            }

            statistics.incrementAttempts();

            // Считаем общий результат (для проверки победы)
            GameResult result = guessChecker.check(secretNumber, guess);

            // Показываем детальный результат по позициям
            gameOutput.showAttemptResult(secretNumber, guess);

            // Можно также показать подробный отчёт (быки/коровы общим числом)
            gameOutput.showAttemptSummary(secretNumber, guess, result);

            if (gameRules.isWin(result)) {
                gameOutput.showWinMessage(statistics.getAttempts());
                isGameOver = true;
            }
        }

        inputReader.close();
    }
}
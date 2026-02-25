// Отвечает за определение правил игры
public class GameRules {
    private static final int WINNING_COWS = 4;

    public boolean isWin(GameResult result) {
        return result.getCows() == WINNING_COWS;
    }
}
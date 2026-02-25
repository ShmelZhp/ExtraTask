// Отвечает за хранение результата попытки
public class GameResult {
    private final int bulls;
    private final int cows;

    public GameResult(int bulls, int cows) {
        this.bulls = bulls;
        this.cows = cows;
    }

    public int getBulls() {
        return bulls;
    }

    public int getCows() {
        return cows;
    }
}
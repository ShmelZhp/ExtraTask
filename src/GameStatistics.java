// Отвечает за подсчет количества попыток
public class GameStatistics {
    private int attempts = 0;

    public void incrementAttempts() {
        attempts++;
    }

    public int getAttempts() {
        return attempts;
    }
}
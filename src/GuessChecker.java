// Отвечает за подсчет количества быков и коров (с учетом повторяющихся цифр)
public class GuessChecker {
    public GameResult check(String secret, String guess) {
        //Текущие коровы и быки
        int cows = 0;
        int bulls = 0;

        int[] secretCount = new int[10]; // счетчик цифр в загаданном числе
        int[] guessCount = new int[10];  // счетчик цифр в предположении

        // Сначала считаем коров и заполняем счетчики
        for (int i = 0; i < secret.length(); i++) {
            char secretChar = secret.charAt(i);
            char guessChar = guess.charAt(i);

            if (secretChar == guessChar) {
                cows++;
            } else {
                secretCount[secretChar - '0']++;
                guessCount[guessChar - '0']++;
            }
        }

        // Считаем быков (минимальное количество совпадающих цифр)
        for (int i = 0; i < 10; i++) {
            bulls += Math.min(secretCount[i], guessCount[i]);
        }

        return new GameResult(bulls, cows);
    }


}
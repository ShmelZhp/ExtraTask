// Отвечает за подсчет соответствий по позициям для детального вывода
public class PositionMatcher {
    private static final int NUMBER_LENGTH = 4;

    /**
     * Возвращает массив строк, где для каждой позиции указано:
     * - "корова" - цифра на своем месте
     * - "бык" - цифра есть, но не на своем месте
     * - "___" - цифры нет в загаданном числе
     */
    public String[] matchPositions(String secret, String guess) {
        String[] result = new String[NUMBER_LENGTH];
        boolean[] secretUsed = new boolean[NUMBER_LENGTH];
        int[] secretCount = new int[10];

        // Подсчитываем количество каждой цифры в загаданном числе
        for (int i = 0; i < secret.length(); i++) {
            secretCount[secret.charAt(i) - '0']++;
        }

        // Сначала ищем коров (цифры на своих местах)
        for (int i = 0; i < NUMBER_LENGTH; i++) {
            if (secret.charAt(i) == guess.charAt(i)) {
                result[i] = "Корова";
                secretUsed[i] = true;
                secretCount[secret.charAt(i) - '0']--;
            }
        }

        // Затем ищем быков (цифры есть, но не на своих местах)
        for (int i = 0; i < NUMBER_LENGTH; i++) {
            if (result[i] != null) continue; // Пропускаем уже найденных коров

            char guessChar = guess.charAt(i);
            int digit = guessChar - '0';

            // Проверяем, есть ли еще неиспользованная цифра в загаданном числе
            if (secretCount[digit] > 0) {
                // Ищем позицию этой цифры в загаданном числе
                for (int j = 0; j < NUMBER_LENGTH; j++) {
                    if (!secretUsed[j] && secret.charAt(j) == guessChar) {
                        result[i] = "Бык";
                        secretUsed[j] = true;
                        secretCount[digit]--;
                        break;
                    }
                }
            } else {
                result[i] = "___";
            }
        }

        return result;
    }
}

// Отвечает за проверку корректности введенного пользователем числа
public class NumberValidator {
    private static final int NUMBER_LENGTH = 4;

    public static boolean isValid(String input) {
        if (input == null || input.length() != NUMBER_LENGTH) {
            return false;
        }

        // Проверка, что все символы - цифры
        for (char c : input.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }

        return true;
    }
}
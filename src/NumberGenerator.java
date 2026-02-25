import java.util.Random;

// Отвечает за генерацию случайного четырехзначного числа (с возможными повторениями)
public class NumberGenerator {
    private static final int NUMBER_LENGTH = 4;
    private final Random random = new Random();

    public String generate() {
        StringBuilder number = new StringBuilder();

        for (int i = 0; i < NUMBER_LENGTH; i++) {
            int digit = random.nextInt(10); // цифры от 0 до 9
            number.append(digit);
        }

        return number.toString();
    }
}
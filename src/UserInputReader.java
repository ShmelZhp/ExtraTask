import java.util.Scanner;

// Отвечает за чтение ввода пользователя
public class UserInputReader {
    private final Scanner scanner = new Scanner(System.in);

    public String getUserGuess() {
        System.out.print("Введите ваше число: ");
        return scanner.nextLine().trim();
    }

    public void close() {
        scanner.close();
    }
}
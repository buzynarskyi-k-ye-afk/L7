import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static final String TEST_TEXT =
            "Hello world code idea Java type programming привіт abc1 tree home";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Оберіть режим роботи:");
        System.out.println("1 - ввести свій рядок");
        System.out.println("2 - використати тестову фразу");
        System.out.print("Ваш вибір: ");
        String choice = scanner.nextLine().trim();

        String text;
        if (choice.equals("1")) {
            System.out.print("Введіть рядок зі словами: ");
            text = scanner.nextLine();
        } else if (choice.equals("2")) {
            text = TEST_TEXT;
            System.out.println("Тестова фраза: " + text);
        } else {
            System.out.println("Невідомий варіант. Завершення програми.");
            return;
        }

        WordFilter filter = new WordFilter();
        String[] latinWords = filter.findLatinWords(text);
        String[] result = filter.findBalancedWords(latinWords);

        System.out.println("Слова лише з латинських літер: " + Arrays.toString(latinWords));
        System.out.println("З них з рівною кількістю голосних і приголосних: " + Arrays.toString(result));
    }
}

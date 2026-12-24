

package RockPaperScissors;

import java.util.Scanner;
import java.util.Random;
import java.io.File;
import java.io.FileNotFoundException;

public class RockPaperScissors {

    public static void main(String[] args) throws FileNotFoundException {

        // 1. Створюємо Scanner і Random
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // 2. Отримуємо ім'я користувача
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("Hello, " + name);

        // Пояснюємо користувачу, що потрібно вводити
        System.out.println("Enter game options separated by commas.");
        System.out.println("For example: rock,paper,scissors,lizard,spock");
        System.out.println("Press Enter to use default options: rock,paper,scissors");

        // 3. Початковий рейтинг
        int rating = 0;

        // 4. Відкриваємо файл рейтингу
        File file = new File("rating.txt");
        Scanner fileScanner = new Scanner(file);

        // 5. Шукаємо рейтинг користувача
        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine().trim();

            // Пропускаємо порожні рядки
            if (line.isEmpty()) {
                continue;
            }

            // Розділяємо ім'я та рейтинг
            String[] parts = line.split("\\s+");

            if (parts.length == 2 && parts[0].equals(name)) {
                rating = Integer.parseInt(parts[1]);
                break;
            }
        }

        fileScanner.close();

        // 6. Користувач вводить список знаків
        String input = scanner.nextLine();

        String[] choices;

        // Якщо введення порожнє — стандартна гра
        if (input.trim().isEmpty()) {
            choices = new String[]{"rock", "paper", "scissors"};
        } else {
            choices = input.split(",", -1);
        }

        // 7. Прибираємо зайві пробіли
        for (int i = 0; i < choices.length; i++) {
            choices[i] = choices[i].trim();
        }

        // 8. Перевіряємо кількість знаків
        if (choices.length < 3 || choices.length % 2 == 0) {
            System.out.println("Invalid number of options");
            scanner.close();
            return;
        }

        // 9. Перевіряємо порожні назви знаків
        for (int i = 0; i < choices.length; i++) {

            if (choices[i].isEmpty()) {
                System.out.println("Invalid option");
                scanner.close();
                return;
            }
        }

        // 10. Перевіряємо дублікати
        boolean hasDuplicates = false;

        for (int i = 0; i < choices.length; i++) {

            for (int j = i + 1; j < choices.length; j++) {

                if (choices[i].equals(choices[j])) {
                    hasDuplicates = true;
                    break;
                }
            }

            if (hasDuplicates) {
                break;
            }
        }

        // Якщо знайдено однакові знаки
        if (hasDuplicates) {
            System.out.println("Duplicate option");
            scanner.close();
            return;
        }

        // 11. Початок гри
        System.out.println("Okay, let's start.");

        // 12. Основний цикл гри
        while (true) {

            String userChoice = scanner.nextLine();

            // Завершення гри
            if (userChoice.equals("!exit")) {
                System.out.println("Bye!");
                break;
            }

            // Перегляд рейтингу
            if (userChoice.equals("!rating")) {
                System.out.println("Your rating: " + rating);
                continue;
            }

            // 13. Шукаємо індекс знака користувача
            int userIndex = -1;

            for (int i = 0; i < choices.length; i++) {

                if (choices[i].equals(userChoice)) {
                    userIndex = i;
                    break;
                }
            }

            // Якщо знак відсутній у списку
            if (userIndex == -1) {
                System.out.println("Invalid input");
                continue;
            }

            // 14. Випадковий вибір комп'ютера
            int computerIndex = random.nextInt(choices.length);

            String computerChoice = choices[computerIndex];

            // 15. Обчислюємо циклічну відстань
            int distance = (computerIndex - userIndex + choices.length)
                    % choices.length;

            // Половина інших знаків
            int half = (choices.length - 1) / 2;

            // 16. Визначаємо результат гри

            // Нічия
            if (distance == 0) {

                rating += 50;

                System.out.println(
                        "There is a draw (" + computerChoice + ")"
                );

                // Програш користувача
            } else if (distance <= half) {

                // Рейтинг не змінюється
                System.out.println(
                        "Sorry, but the computer chose " + computerChoice
                );

                // Перемога користувача
            } else {

                rating += 100;

                System.out.println(
                        "Well done. The computer chose "
                                + computerChoice + " and failed"
                );
            }
        }

        // 17. Закриваємо Scanner
        scanner.close();
    }
}


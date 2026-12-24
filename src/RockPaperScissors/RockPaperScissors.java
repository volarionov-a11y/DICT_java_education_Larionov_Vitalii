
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

        // 3. Початковий рейтинг
        int rating = 0;

        // 4. Відкриваємо файл рейтингу
        File file = new File("rating.txt");
        Scanner fileScanner = new Scanner(file);

        // 5. Шукаємо рейтинг користувача у файлі
        while (fileScanner.hasNextLine()) {

            String line = fileScanner.nextLine();

            // Розділяємо рядок на ім'я та очки
            String[] parts = line.split(" ");

            // Перевіряємо ім'я
            if (parts[0].equals(name)) {

                // Перетворюємо String на int
                rating = Integer.parseInt(parts[1]);
                break;
            }
        }

        fileScanner.close();

        // 6. Масив варіантів гри
        String[] choices = {"rock", "paper", "scissors"};

        // 7. Основний цикл гри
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

            // Перевірка правильності введення
            if (!userChoice.equals("rock")
                    && !userChoice.equals("paper")
                    && !userChoice.equals("scissors")) {

                System.out.println("Invalid input");
                continue;
            }

            // 8. Випадковий вибір комп'ютера
            int index = random.nextInt(choices.length);
            String computerChoice = choices[index];

            // 9. Визначення результату гри

            // Нічия
            if (userChoice.equals(computerChoice)) {

                rating += 50;

                System.out.println(
                        "There is a draw (" + computerChoice + ")"
                );

                // Перемога користувача
            } else if (
                    (userChoice.equals("rock") && computerChoice.equals("scissors"))
                            ||
                            (userChoice.equals("scissors") && computerChoice.equals("paper"))
                            ||
                            (userChoice.equals("paper") && computerChoice.equals("rock"))
            ) {

                rating += 100;

                System.out.println(
                        "Well done. The computer chose " + computerChoice + " and failed"
                );

                // Програш користувача
            } else {

                // Рейтинг не змінюється
                System.out.println(
                        "Sorry, but the computer chose " + computerChoice
                );
            }
        }

        scanner.close();
    }
}

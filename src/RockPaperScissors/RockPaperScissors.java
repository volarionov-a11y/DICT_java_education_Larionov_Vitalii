package RockPaperScissors; // Пакет нашої гри

import java.util.Scanner; // Для введення даних

public class RockPaperScissors {

    public static void main(String[] args) {

        // Створюємо об'єкт Scanner
        Scanner scanner = new Scanner(System.in);

        // Отримуємо вибір користувача
        String userChoice = scanner.nextLine();

        // Змінна для вибору комп'ютера
        String computerChoice;
        if (userChoice.equals("rock")) {
            computerChoice = "paper";

        } else if (userChoice.equals("paper")) {
            computerChoice = "scissors";

        } else if (userChoice.equals("scissors")) {
            computerChoice = "rock";
        }
        else {
            System.out.println("Invalid input");
            return;
        }
        System.out.println(
                "Sorry, but the computer chose " + computerChoice
        );
    }

}


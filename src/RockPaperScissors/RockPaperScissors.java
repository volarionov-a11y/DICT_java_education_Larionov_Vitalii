package RockPaperScissors; // Пакет нашої гри

import java.util.Scanner; // Для введення даних
import java.util.Random;

public class RockPaperScissors {

    public static void main(String[] args) {

        // Створюємо об'єкт Scanner
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();


        // Отримуємо вибір користувача

        // Змінна для вибору комп'ютера

        String[] choices = {"rock", "paper", "scissors"};




        while (true) {

            String userChoice = scanner.nextLine();


            if (userChoice.equals("!exit")) {
                System.out.println("Bye!");
                break;
            }

           if (!userChoice.equals("rock")
                    && !userChoice.equals("paper")
                    && !userChoice.equals("scissors")) {
                System.out.println("Invalid input");
                continue;
            }
            int index = random.nextInt(choices.length);
            String computerChoice = choices[index];

            if (userChoice.equals(computerChoice)) {
                System.out.println(
                        "There is a draw (" + computerChoice + ")"
                );
                // Нічия
            }

            else if (
                    (userChoice.equals("rock") && computerChoice.equals("scissors"))
                            ||
                            (userChoice.equals("scissors") && computerChoice.equals("paper"))
                            ||
                            (userChoice.equals("paper") && computerChoice.equals("rock"))
            ) {
                System.out.println(
                        "Well done. The computer chose " + computerChoice + " and failed"
                );
            }


            else {
                System.out.println(
                        "Sorry, but the computer chose " + computerChoice
                );

            }






        }


    }

}


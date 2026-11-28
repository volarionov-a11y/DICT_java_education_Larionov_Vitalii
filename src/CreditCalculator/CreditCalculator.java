
package CreditCalculator; // Пакет нашої програми

import java.util.Scanner; // Для зчитування даних
import java.util.Locale; // Для дробових чисел із крапкою
import java.util.InputMismatchException; // Для обробки помилок введення

// Основний клас кредитного калькулятора
public class CreditCalculator {



    // Метод повертає щомісячний платіж типу double
    private static double calculatePayment(
            double principal, // Сума кредиту
            int periods, // Кількість місяців
            double annualInterest // Річна ставка у відсотках
    ) {

        // Перетворюємо річну ставку на місячну
        double monthlyRate = annualInterest / 1200.0;

        // Якщо кредит без відсотків
        if (monthlyRate == 0) {

            // Просто ділимо суму на кількість місяців
            return principal / periods;
        }

        // Обчислюємо (1 + i) у степені n
        double power = Math.pow(1 + monthlyRate, periods);

        // Формула ануїтетного платежу:

        return principal * monthlyRate * power / (power - 1);
    }



    // Метод повертає цілу кількість місяців
    private static int calculateMonths(
            double principal, // Сума кредиту
            double payment, // Щомісячний платіж
            double annualInterest // Річна ставка
    ) {

        // Отримуємо місячну відсоткову ставку
        double monthlyRate = annualInterest / 1200.0;

        // Змінна для кількості місяців
        double months;

        // Якщо ставка дорівнює нулю
        if (monthlyRate == 0) {

            // Кількість місяців = кредит / платіж
            months = principal / payment;

        } else {

            // Платіж повинен бути більшим за
            // відсотки, які нараховуються за місяць
            if (payment <= principal * monthlyRate) {

                // Інакше кредит не погашається
                throw new IllegalArgumentException(
                        "Payment is too small"
                );
            }

            // Формула з логарифмом:
            // n = log(A / (A - i*P)) / log(1+i)
            months = Math.log(
                    payment / (payment - principal * monthlyRate)
            ) / Math.log(1 + monthlyRate);
        }

        // Перевіряємо, чи результат коректний
        // та поміщається в тип int
        if (!Double.isFinite(months)
                || months > Integer.MAX_VALUE) {

            throw new IllegalArgumentException(
                    "Invalid number of months"
            );
        }

        // Округлюємо кількість місяців вгору
        // та перетворюємо результат на int
        return (int) Math.ceil(months);
    }




    // Метод повертає розраховану суму кредиту
    private static double calculatePrincipal(
            double payment, // Щомісячний платіж
            int periods, // Кількість місяців
            double annualInterest // Річна ставка
    ) {

        // Перетворюємо відсотки на місячну ставку
        double monthlyRate = annualInterest / 1200.0;

        // Якщо відсоткова ставка нульова
        if (monthlyRate == 0) {

            // Сума кредиту = платіж * кількість місяців
            return payment * periods;
        }

        // Обчислюємо (1+i)^n
        double power = Math.pow(1 + monthlyRate, periods);

        // Формула початкової суми кредиту:
        // P = A * ((1+i)^n - 1) / (i * (1+i)^n)
        return payment * (power - 1) / (monthlyRate * power);
    }




    // Метод нічого не повертає, лише виводить результат
    private static void printDuration(int totalMonths) {

        // Цілочисельне ділення визначає кількість років
        int years = totalMonths / 12;

        // Оператор % повертає остачу — місяці
        int months = totalMonths % 12;

        // Створюємо рядок, у який запишемо тривалість
        String duration = "";

        // Якщо є хоча б один повний рік
        if (years > 0) {

            // Для одного року — year, для інших — years
            duration = years + (years == 1 ? " year" : " years");
        }

        // Якщо залишилися місяці
        if (months > 0) {

            // Якщо вже є роки, додаємо "and"
            if (years > 0) {
                duration += " and ";
            }

            // Додаємо кількість місяців
            // Враховуємо однину та множину
            duration += months + (months == 1 ? " month" : " months");
        }

        // Виводимо кінцевий результат
        System.out.println(
                "It will take " + duration + " to repay this loan!"
        );
    }




    // Виконання програми починається тут
    public static void main(String[] args) {

        // Створюємо об'єкт для введення даних
        // Locale.US дозволяє писати 5.6 замість 5,6
        Scanner scanner =
                new Scanner(System.in).useLocale(Locale.US);

        // Виводимо меню вибору операції
        System.out.println("What do you want to calculate?");
        System.out.println(
                "type \"n\" for number of monthly payments,"
        );
        System.out.println(
                "type \"a\" for annuity monthly payment amount,"
        );
        System.out.println(
                "type \"p\" for loan principal:"
        );

        // Зчитуємо вибір користувача
        String choice = scanner.next();

        // try — блок, у якому можуть виникнути помилки
        try {

            // Визначаємо операцію за введеною літерою
            switch (choice) {



                case "n": {

                    // Запитуємо суму кредиту
                    System.out.println("Enter the loan principal:");

                    // Зчитуємо суму кредиту
                    double principal = scanner.nextDouble();

                    // Запитуємо щомісячний платіж
                    System.out.println("Enter the monthly payment:");

                    // Зчитуємо платіж
                    double payment = scanner.nextDouble();

                    // Запитуємо річну відсоткову ставку
                    System.out.println("Enter the loan interest:");

                    // Зчитуємо відсоткову ставку
                    double interest = scanner.nextDouble();

                    // Перевіряємо правильність параметрів
                    if (principal <= 0 || payment <= 0 || interest < 0) {
                        throw new IllegalArgumentException();
                    }

                    // Викликаємо метод розрахунку місяців
                    int months =
                            calculateMonths(principal, payment, interest);

                    // Виводимо роки та місяці
                    printDuration(months);

                    // Завершуємо case
                    break;
                }




                case "a": {

                    // Запитуємо суму кредиту
                    System.out.println("Enter the loan principal:");

                    // Зчитуємо суму кредиту
                    double principal = scanner.nextDouble();

                    // Запитуємо кількість місяців
                    System.out.println("Enter the number of periods:");

                    // Зчитуємо кількість місяців
                    int periods = scanner.nextInt();

                    // Запитуємо відсоткову ставку
                    System.out.println("Enter the loan interest:");

                    // Зчитуємо ставку
                    double interest = scanner.nextDouble();

                    // Перевіряємо введені значення
                    if (principal <= 0 || periods <= 0 || interest < 0) {
                        throw new IllegalArgumentException();
                    }

                    // Обчислюємо платіж та округлюємо вгору
                    long payment = (long) Math.ceil(
                            calculatePayment(principal, periods, interest)
                    );

                    // Виводимо результат
                    System.out.println(
                            "Your monthly payment = " + payment + "!"
                    );

                    break;
                }




                case "p": {

                    // Запитуємо ануїтетний платіж
                    System.out.println("Enter the annuity payment:");

                    // Зчитуємо платіж (може бути дробовим)
                    double payment = scanner.nextDouble();

                    // Запитуємо кількість місяців
                    System.out.println("Enter the number of periods:");

                    // Зчитуємо кількість місяців
                    int periods = scanner.nextInt();

                    // Запитуємо річну ставку
                    System.out.println("Enter the loan interest:");

                    // Зчитуємо ставку
                    double interest = scanner.nextDouble();

                    // Перевіряємо коректність параметрів
                    if (payment <= 0 || periods <= 0 || interest < 0) {
                        throw new IllegalArgumentException();
                    }

                    // Обчислюємо суму кредиту
                    // Math.round() округлює до найближчого цілого
                    long principal = Math.round(
                            calculatePrincipal(payment, periods, interest)
                    );

                    // Виводимо суму кредиту
                    System.out.println(
                            "Your loan principal = " + principal + "!"
                    );

                    break;
                }


                // Якщо введено невідому літеру
                default:
                    System.out.println("Incorrect parameters");
            }

            // Перехоплюємо помилки введення чи розрахунків
        } catch (InputMismatchException | IllegalArgumentException e) {

            // Повідомляємо про некоректні параметри
            System.out.println("Incorrect parameters");
        }
    }
}


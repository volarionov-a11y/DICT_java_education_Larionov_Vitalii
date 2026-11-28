
package CreditCalculator;


public class CreditCalculator {



    public static void main(String[] args) {

        try {

            // Отримуємо параметри командного рядка
            String type = System.getProperty("type");
            String principalText = System.getProperty("principal");
            String paymentText = System.getProperty("payment");
            String periodsText = System.getProperty("periods");
            String interestText = System.getProperty("interest");

            // Перевіряємо тип кредиту
            if (!"annuity".equals(type) && !"diff".equals(type)) {

                throw new IllegalArgumentException("Invalid type");
            }

            // Перетворюємо відсоткову ставку на число
            double interest = parseInterest(interestText);

            // Створюємо ОБ'ЄКТ класу CalculatorLogic
            // Передаємо відсоткову ставку в конструктор
            CalculatorLogic logic = new CalculatorLogic(interest);




            if ("diff".equals(type)) {


                if (principalText == null
                        || periodsText == null
                        || paymentText != null) {

                    throw new IllegalArgumentException(
                            "Invalid diff parameters"
                    );
                }

                // Зчитуємо та перевіряємо суму кредиту
                double principal = parsePositiveDouble(principalText);

                // Зчитуємо кількість місяців
                int periods = parsePositiveInt(periodsText);

                // Об'єкт logic розраховує всі платежі
                long[] payments =
                        logic.calculateDifferentiatedPayments(
                                principal, periods
                        );

                // Об'єкт logic обчислює переплату
                long overpayment =
                        logic.calculateOverpayment(payments, principal);

                // Виводимо платежі за всі місяці
                for (int month = 0; month < payments.length; month++) {

                    System.out.println(
                            "Month " + (month + 1) +
                                    ": payment is " + payments[month]
                    );
                }

                // Виводимо переплату
                System.out.println("Overpayment = " + overpayment);

            } else {


                // Рахуємо відомі параметри
                int known = 0;

                if (principalText != null) {
                    known++;
                }

                if (paymentText != null) {
                    known++;
                }

                if (periodsText != null) {
                    known++;
                }

                // Повинні бути відомі рівно два параметри
                if (known != 2) {

                    throw new IllegalArgumentException(
                            "Expected exactly two values"
                    );
                }




                if (paymentText == null) {

                    // Отримуємо суму кредиту
                    double principal = parsePositiveDouble(principalText);

                    // Отримуємо кількість місяців
                    int periods = parsePositiveInt(periodsText);

                    // Викликаємо метод об'єкта logic
                    long payment = ceilToLong(
                            logic.calculatePayment(principal, periods)
                    );


                    System.out.println(
                            "Your annuity payment = " + payment + "!"
                    );




                } else if (periodsText == null) {

                    // Отримуємо суму кредиту
                    double principal = parsePositiveDouble(principalText);

                    // Отримуємо щомісячний платіж
                    double payment = parsePositiveDouble(paymentText);

                    // Обчислюємо кількість місяців
                    int months = logic.calculateMonths(
                            principal, payment
                    );


                    printDuration(months);




                } else {

                    // Отримуємо щомісячний платіж
                    double payment = parsePositiveDouble(paymentText);

                    // Отримуємо кількість місяців
                    int periods = parsePositiveInt(periodsText);

                    // Викликаємо метод об'єкта
                    double principal = logic.calculatePrincipal(
                            payment, periods
                    );

                    // Округлюємо суму кредиту вниз
                    long roundedPrincipal = floorToLong(principal);


                    System.out.println(
                            "Your loan principal = " +
                                    roundedPrincipal + "!"
                    );
                }
            }

        } catch (IllegalArgumentException e) {

            // Обробляємо неправильні параметри
            System.out.println("Incorrect parameters");
        }
    }




    // Перетворюємо текст на додатне дробове число
    private static double parsePositiveDouble(String value) {

        if (value == null) {
            throw new IllegalArgumentException("Missing value");
        }

        double number = Double.parseDouble(value);

        if (!Double.isFinite(number) || number <= 0) {
            throw new IllegalArgumentException("Invalid number");
        }

        return number;
    }

    // Перетворюємо текст на додатне ціле число
    private static int parsePositiveInt(String value) {

        if (value == null) {
            throw new IllegalArgumentException("Missing periods");
        }

        int periods = Integer.parseInt(value);

        if (periods <= 0) {
            throw new IllegalArgumentException("Invalid periods");
        }

        return periods;
    }

    // Перевіряємо відсоткову ставку
    private static double parseInterest(String value) {

        if (value == null) {
            throw new IllegalArgumentException("Missing interest");
        }

        double interest = Double.parseDouble(value);

        if (!Double.isFinite(interest) || interest < 0) {
            throw new IllegalArgumentException("Invalid interest");
        }

        return interest;
    }




    // Округлення платежу вгору
    private static long ceilToLong(double number) {

        if (!Double.isFinite(number)
                || number <= 0
                || number >= Long.MAX_VALUE) {

            throw new IllegalArgumentException("Invalid result");
        }

        return (long) Math.ceil(number);
    }

    // Округлення суми кредиту вниз
    private static long floorToLong(double number) {

        if (!Double.isFinite(number)
                || number <= 0
                || number >= Long.MAX_VALUE) {

            throw new IllegalArgumentException("Invalid result");
        }

        return (long) Math.floor(number);
    }



    private static void printDuration(int totalMonths) {

        // Обчислюємо повні роки
        int years = totalMonths / 12;

        // Обчислюємо місяці, що залишилися
        int months = totalMonths % 12;

        String duration = "";

        // Додаємо роки
        if (years > 0) {
            duration = years + (years == 1 ? " year" : " years");
        }

        // Додаємо місяці
        if (months > 0) {

            if (years > 0) {
                duration += " and ";
            }

            duration += months +
                    (months == 1 ? " month" : " months");
        }

        System.out.println(
                "It will take " + duration + " to repay this loan!"
        );
    }
}



package CreditCalculator;


public class CalculatorLogic {



    private final double monthlyRate;




    // Створюємо калькулятор із заданою річною ставкою
    public CalculatorLogic(double annualInterest) {

        // Перевіряємо, щоб ставка не була від'ємною
        // або нескінченною
        if (!Double.isFinite(annualInterest)
                || annualInterest < 0) {

            throw new IllegalArgumentException(
                    "Invalid interest"
            );
        }



        this.monthlyRate = annualInterest / 1200.0;
    }






    public double calculatePayment(
            double principal,
            int periods
    ) {

        // Перевіряємо суму кредиту
        checkPositive(principal);

        // Перевіряємо кількість місяців
        checkPeriods(periods);


        if (monthlyRate == 0.0) {

            return principal / periods;
        }


        double power = Math.pow(
                1.0 + monthlyRate, periods
        );


        double payment =
                principal * monthlyRate * power / (power - 1.0);

        // Перевіряємо обчислений результат
        checkPositive(payment);

        // Повертаємо платіж без округлення
        return payment;
    }




    public int calculateMonths(
            double principal,
            double payment
    ) {

        // Перевіряємо введені значення
        checkPositive(principal);
        checkPositive(payment);

        double months;


        if (monthlyRate == 0.0) {

            months = principal / payment;

        } else {

            // Платіж повинен покривати місячні відсотки
            if (payment <= principal * monthlyRate) {

                throw new IllegalArgumentException(
                        "Payment doesn't cover interest"
                );
            }


            months = Math.log(
                    payment / (payment - principal * monthlyRate)
            ) / Math.log(1.0 + monthlyRate);
        }


        if (!Double.isFinite(months)
                || months <= 0.0
                || months > Integer.MAX_VALUE) {

            throw new IllegalArgumentException(
                    "Invalid months"
            );
        }


        return (int) Math.ceil(months);
    }




    public double calculatePrincipal(
            double payment,
            int periods
    ) {

        // Перевіряємо параметри
        checkPositive(payment);
        checkPeriods(periods);


        if (monthlyRate == 0.0) {

            double result = payment * periods;

            checkPositive(result);

            return result;
        }


        double power = Math.pow(
                1.0 + monthlyRate, periods
        );


        double principal =
                payment * (power - 1.0) / (monthlyRate * power);


        checkPositive(principal);

        return principal;
    }




    // Повертаємо масив платежів за всі місяці
    public long[] calculateDifferentiatedPayments(
            double principal,
            int periods
    ) {

        // Перевіряємо параметри
        checkPositive(principal);
        checkPeriods(periods);

        // Створюємо масив для платежів
        long[] payments = new long[periods];

        // Частина основного боргу, яку гасимо щомісяця
        double principalPart = principal / periods;

        // Перебираємо кожен місяць
        for (int month = 1; month <= periods; month++) {

            // Визначаємо залишок боргу на початок місяця
            double remainingDebt =
                    principal - principalPart * (month - 1);

            // Місячний платіж = частина боргу + відсотки
            double exactPayment =
                    principalPart + monthlyRate * remainingDebt;

            // Округлюємо платіж і записуємо в масив

            payments[month - 1] = ceilToLong(exactPayment);
        }


        return payments;
    }




    public long calculateOverpayment(
            long[] payments,
            double principal
    ) {

        // Перевіряємо суму кредиту
        checkPositive(principal);

        double totalPaid = 0.0;

        // Перебираємо масив платежів
        for (long payment : payments) {

            // Додаємо кожен платіж до загальної суми
            totalPaid += payment;
        }

        // Переплата = усі платежі - сума кредиту
        double overpayment = Math.ceil(
                totalPaid - principal
        );

        // Переплата не повинна бути від'ємною
        if (!Double.isFinite(overpayment)
                || overpayment < 0
                || overpayment >= Long.MAX_VALUE) {

            throw new IllegalArgumentException(
                    "Invalid overpayment"
            );
        }


        return (long) overpayment;
    }




    // Округлення додатного числа вгору до long
    private static long ceilToLong(double value) {

        // Перевіряємо коректність числа та діапазон
        if (!Double.isFinite(value)
                || value <= 0
                || value >= Long.MAX_VALUE) {

            throw new IllegalArgumentException(
                    "Invalid amount"
            );
        }

        // Округлюємо вгору
        return (long) Math.ceil(value);
    }

    // Перевірка додатного числа
    private static void checkPositive(double value) {

        if (!Double.isFinite(value) || value <= 0) {

            throw new IllegalArgumentException(
                    "Value must be positive"
            );
        }
    }

    // Перевірка додатної кількості місяців
    private static void checkPeriods(int periods) {

        if (periods <= 0) {

            throw new IllegalArgumentException(
                    "Periods must be positive"
            );
        }
    }
}


package CreditCalculator;
import java.util.Scanner;

public class CreditCalculator {
    public static void main(String[] args) {


            Scanner scanner = new Scanner(System.in);


            System.out.println("Enter the loan principal:");


            int principal = scanner.nextInt();

            if (principal <= 0) {
                System.out.println("Incorrect parameters");
                return;
            }


            System.out.println("What do you want to calculate?");


            System.out.println(
                    "type \"m\" - for number of monthly payments,"
            );


            System.out.println(
                    "type \"p\" - for the monthly payment:"
            );


            String choice = scanner.next();


            if (choice.equals("m")) {


                System.out.println("Enter the monthly payment:");


                int monthlyPayment = scanner.nextInt();


                if (monthlyPayment <= 0) {
                    System.out.println("Incorrect parameters");
                    return;
                }


                int months = (int) Math.ceil(
                        (double) principal / monthlyPayment
                );


                if (months == 1) {


                    System.out.println(
                            "It will take 1 month to repay the loan"
                    );

                } else {


                    System.out.println(
                            "It will take " + months +
                                    " months to repay the loan"
                    );
                }


            } else if (choice.equals("p")) {


                System.out.println("Enter the number of months:");


                int months = scanner.nextInt();


                if (months <= 0) {
                    System.out.println("Incorrect parameters");
                    return;
                }


                int monthlyPayment = (int) Math.ceil(
                        (double) principal / months
                );



                int lastPayment = principal -
                        (months - 1) * monthlyPayment;


                if (monthlyPayment == lastPayment) {


                    System.out.println(
                            "Your monthly payment = " + monthlyPayment
                    );

                } else {


                    System.out.println(
                            "Your monthly payment = " + monthlyPayment +
                                    " and the last payment = " + lastPayment + "."
                    );
                }

            } else {


                System.out.println("Incorrect parameters");
            }

        }


}
